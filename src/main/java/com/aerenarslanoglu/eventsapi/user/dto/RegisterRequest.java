package com.aerenarslanoglu.eventsapi.user.dto;

import com.aerenarslanoglu.eventsapi.user.entity.Role;

public record RegisterRequest(String username, String password, Role role) {
}
