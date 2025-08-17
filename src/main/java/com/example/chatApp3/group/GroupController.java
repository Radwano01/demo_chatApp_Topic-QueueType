package com.example.chatApp3.group;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;

    @MessageMapping("/group")
    public Group handleGroup(@Payload GroupDTO groupDTO){
        if(groupDTO.getGroupId() == null) {
            return groupService.save(groupDTO.getGroupName(), groupDTO.getCreatorId());
        }else{
            return groupService.edit(groupDTO.getGroupId(), groupDTO.getCreatorId(), groupDTO.getGroupName());
        }
    }

    @MessageMapping("/groupUser")
    public Group handleGroupUser(@Payload GroupUserDTO groupUserDTO){
        if(groupUserDTO.getCreatorId() == null && groupUserDTO.getRole() == null){
            return groupService.addUserToGroup(groupUserDTO.getGroupId(), groupUserDTO.getUserId());
        }else if(groupUserDTO.getUserId() == null && groupUserDTO.getRole() == null){
            groupService.delete(groupUserDTO.getGroupId(), groupUserDTO.getCreatorId());
            return null;
        }else{
            return groupService.changeUserRole(groupUserDTO.getGroupId(), groupUserDTO.getCreatorId(),
                groupUserDTO.getUserId(), groupUserDTO.getRole());
        }
    }

    @GetMapping("/users/{userId}/groups")
    public ResponseEntity<List<Group>> getUserGroup(@PathVariable String userId){
        return ResponseEntity.ok(groupService.getUserGroups(userId));
    }
}
