package kh.edu.istad.javarestapipractice.service.impl;

import kh.edu.istad.javarestapipractice.dto.UserAddDto;
import kh.edu.istad.javarestapipractice.dto.UserDto;
import kh.edu.istad.javarestapipractice.model.User;
import kh.edu.istad.javarestapipractice.repository.UserRepository;
import kh.edu.istad.javarestapipractice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

// User Service Implementation
@Service // refer to business logic and transaction
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public void deleteById(UUID id) {

    }

    @Override
    public UserDto getById(UUID id) {
        return userRepository.findById(id)
                .map(user -> new UserDto(user.getId(), user.getFullName()))
                .orElse(null);
    }

    @Override
    public UserDto addNew(UserAddDto userAddDto) {
        User user = new User();
        user.setId(UUID.randomUUID());
        user.setFullName(userAddDto.fullName());
        user.setUsername(userAddDto.username());
        user.setPassword(userAddDto.password());
        User savedUser = userRepository.save(user);
        return new UserDto(savedUser.getId(), savedUser.getFullName());
    }

    @Override
    public List<UserDto> getAll() {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserDto(user.getId(), user.getFullName()))
                .toList();
    }

}