package istad.resourceserver.dto;

import java.time.LocalDate;

public record UserRequest(
        String username,
        String gender,
        String email,
        String password,
        String phoneNumber,
        String city,
        String status
) {
}
