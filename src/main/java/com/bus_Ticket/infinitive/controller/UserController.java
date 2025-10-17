package com.bus_Ticket.infinitive.controller;

import com.bus_Ticket.infinitive.dto.UserDto;
import com.bus_Ticket.infinitive.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // ✅ Register User
    @PostMapping("/register")
    public UserDto registerUser(@RequestBody UserDto userDto) {
        return userService.registerUser(userDto);
    }

    // ✅ Get All Users
    @GetMapping("/all")
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers();
    }

    // ✅ Check if user is registered by WhatsApp number
    @GetMapping("/check")
    public ResponseEntity<Map<String, String>> checkUser(@RequestParam String whatsappNumber) {
        return userService.checkUserByWhatsApp(whatsappNumber);
    }
}
