package kh.edu.istad.javarestapipractice.dto;

public record UserAddDto(
        String username,
        String password,
        String fullName
) {
}