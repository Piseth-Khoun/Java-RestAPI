package kh.edu.istad.javarestapipractice.dto;

import java.util.UUID;

public record UserDto(
        UUID id,
        String fullName
) {
}
