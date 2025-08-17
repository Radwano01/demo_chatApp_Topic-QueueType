package com.example.chatApp3.user;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public void connect(User user){
        var savedUser = userRepository.findById(user.getNickName()).orElse(null);
        if(savedUser != null) {
            savedUser.setStatus(Status.ONLINE);
            userRepository.save(savedUser);
        }
    }


    public void disconnect(User user){
        var storedUser = userRepository.findById(user.getNickName()).orElse(null);
        if(storedUser != null){
            storedUser.setStatus(Status.OFFLINE);
            userRepository.save(storedUser);
        }
    }

    public List<User> findAllUser(){

        var onlineUsers = userRepository.findAllByStatus(Status.ONLINE);

        if(onlineUsers == null) return new ArrayList<>();

        return onlineUsers;
    }

    public User register(User user) {
        var checkIfExistsUser = userRepository.findById(user.getNickName()).orElse(null);

        if(checkIfExistsUser == null){
            user.setStatus(Status.OFFLINE);
            userRepository.save(user);
            return user;
        }

        return user;
    }

    public boolean changeStatus(String nickName, Status status) {
        var savedUser = userRepository.findById(nickName).orElse(null);
        if(savedUser == null) return false;

        savedUser.setStatus(status);
        userRepository.save(savedUser);
        return true;
    }
}
