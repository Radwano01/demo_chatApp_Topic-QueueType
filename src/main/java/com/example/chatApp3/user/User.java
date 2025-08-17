package com.example.chatApp3.user;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Document(collection = "users")
public class User {

    @Id
    private String nickName;
    private String fullName;

    @Field(targetType = FieldType.STRING)
    private Status status;

    private List<String> groupsId = new ArrayList<>();
}
