package com.example.chatApp3.user;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserRestController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.register(user));
    }

    @PutMapping("/users/{nickName}/status/{status}")
    public boolean changeStatus(@PathVariable String nickName, @PathVariable Status status) {
        return userService.changeStatus(nickName, status);
    }
}
