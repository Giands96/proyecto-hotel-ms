package com.hotel.reservas.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-auth")
public interface UserControllerClient {

    @GetMapping("/api/users/{username}")
    UserResponse getUserByUsername(@PathVariable("username") String username);


    public record UserResponse(String username, String email, String role) {}
}