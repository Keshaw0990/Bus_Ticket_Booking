package com.bus_Ticket.infinitive.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserDto {

    private long id;

    @JsonProperty("fullName") // maps JSON fullName → DTO name
    private String name;

    private String email;
    private String password;
    private String role;

    @JsonProperty("whatsappNumber") // maps JSON whatsappNumber → DTO whatsId
    private String whatsId;

    private LocalDateTime createdAt; // ✅ creation timestamp
}
