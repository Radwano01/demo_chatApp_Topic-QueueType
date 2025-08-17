package com.example.chatApp3.group;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;


public interface GroupRepository extends MongoRepository<Group, String> {
    @Query("{ 'roles.?0' : { $exists: true } }")
    List<Group> findAllByUserId(String userId);
}
