package com.bus_Ticket.infinitive.service;

import com.bus_Ticket.infinitive.dto.UserDto;
import com.bus_Ticket.infinitive.entity.User;
import com.bus_Ticket.infinitive.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // ✅ Register User
    public UserDto registerUser(UserDto userDto) {
        User user = User.builder()
                .fullName(userDto.getName())
                .email(userDto.getEmail())
                .whatsappNumber(userDto.getWhatsId())
                .build();

        User savedUser = userRepository.save(user);
        return mapToDto(savedUser);
    }

    // ✅ Get All Users
    public List<UserDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    // ✅ Check if user is registered by WhatsApp number
    public ResponseEntity<Map<String, String>> checkUserByWhatsApp(String whatsappNumber) {
        User user = userRepository.findByWhatsappNumber(whatsappNumber);
        Map<String, String> response = new HashMap<>();

        if (user != null) {
            response.put("status", "success");
            response.put("message", "User is already registered successfully!");
            return ResponseEntity.ok(response); // ✅ HTTP 200
        } else {
            response.put("status", "error");
            response.put("message", "User is not registered!");
            return ResponseEntity.badRequest().body(response); // ✅ HTTP 400
        }
    }

    // ✅ Helper: Convert Entity → DTO
    private UserDto mapToDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setWhatsId(user.getWhatsappNumber());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }
}
