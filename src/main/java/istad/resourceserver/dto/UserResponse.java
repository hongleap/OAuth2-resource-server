package istad.resourceserver.dto;

import java.time.LocalDate;

public record UserResponse(
        String username,
        String gender,
        String email,
        String password,
        String phoneNumber,
        String city,
        String status
) {
}
