package com.mobilise.MultiTenancy.user;

import com.mobilise.MultiTenancy.multitenancy.context.TenantContextHolder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserRepository userRepository;

    @GetMapping
    ResponseEntity<List<User>> getAllUsers(){
        return ResponseEntity.of(Optional.of(userRepository.findAll()));
    }

    @PostMapping
    ResponseEntity<User> addUser(@RequestBody User user){
        return ResponseEntity.ok(userRepository.save(user));
    }

    @GetMapping("/test")
    public String test() {
        return "Current Tenant: " + TenantContextHolder.getTenantTIdentifier();
    }
}
