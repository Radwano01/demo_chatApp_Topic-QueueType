package com.example.chatApp3.group;

import lombok.Data;

@Data
public class GroupUserDTO {
    private String groupId;
    private String creatorId;
    private String userId;
    private Roles role;
}
