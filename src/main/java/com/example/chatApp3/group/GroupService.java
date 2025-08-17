package com.example.chatApp3.group;


import com.example.chatApp3.user.Status;
import com.example.chatApp3.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;

    private final UserRepository userRepository;


    public Group save(String groupName, String creatorId){
        var savedUser = userRepository.findById(creatorId).orElse(null);

        if(savedUser != null){
            Map<String, Roles> roles = new HashMap<>();
            roles.put(creatorId, Roles.OWNER);

            var newGroup = Group.builder().name(groupName).roles(roles).build();

            groupRepository.save(newGroup);

            return newGroup;
        }

        return null;
    }


    public Group edit(String groupId, String editorId, String groupName){
        var savedGroup = findGroupById(groupId);

        if(savedGroup != null){
            var editorRole = savedGroup.getRoles().get(editorId);

            if(editorRole != null){
                if(editorRole.equals(Roles.OWNER) || editorRole.equals(Roles.ADMIN)){
                    savedGroup.setName(groupName);
                    return groupRepository.save(savedGroup);
                }

            }

        }

        return null;
    }

    public void delete(String groupId, String creatorId){
        var savedGroup = findGroupById(groupId);

        if(savedGroup != null){
            var groupOwner = savedGroup.getRoles().get(creatorId);

            if(groupOwner != null && groupOwner.equals(Roles.OWNER)){
                groupRepository.deleteById(groupId);
            }
        }
    }

    public Group addUserToGroup(String groupId, String userId){
        var savedGroup = findGroupById(groupId);

        if(savedGroup != null){
            if(!savedGroup.getRoles().containsKey(userId)){
                savedGroup.getRoles().put(userId, Roles.USER);
                groupRepository.save(savedGroup);
            }
        }

        return savedGroup;
    }

    public Group changeUserRole(String groupId, String creatorId, String userId, Roles role){
        var savedGroup = findGroupById(groupId);

        if(savedGroup != null && savedGroup.getRoles().containsKey(creatorId) && savedGroup.getRoles().containsKey(userId)){
            if(savedGroup.getRoles().get(creatorId).equals(Roles.OWNER)){
                var savedUserRole = savedGroup.getRoles().get(userId);

                if(!savedUserRole.equals(role)){
                    savedGroup.getRoles().put(userId, role);
                    groupRepository.save(savedGroup);
                }
            }

            return null;
        }

        return savedGroup;
    }

    public List<Group> getUserGroups(String userId){
        var userGroups = groupRepository.findAllByUserId(userId);

        if(userGroups == null) return new ArrayList<>();

        return userGroups;
    }


    private Group findGroupById(String groupId){
        return groupRepository.findById(groupId).orElse(null);
    }
}
