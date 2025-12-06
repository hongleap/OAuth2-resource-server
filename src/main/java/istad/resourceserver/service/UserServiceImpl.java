package istad.resourceserver.service;

import istad.resourceserver.domain.User;
import istad.resourceserver.dto.UserRequest;
import istad.resourceserver.dto.UserResponse;
import istad.resourceserver.mapper.UserMapper;
import istad.resourceserver.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse createUser(UserRequest userRequest) {
        User user = User.builder()
                .uuid(UUID.randomUUID().toString())
                .username(userRequest.username())
                .gender(userRequest.gender())
                .email(userRequest.email())
                .password(userRequest.password())
                .phoneNumber(userRequest.phoneNumber())
                .city(userRequest.city())
                .status(userRequest.status())
                .build();
        User saveUser = userRepository.save(user);

        return userMapper.toUserResponse(saveUser);
    }

    @Override
    public Page<UserResponse> findAll(Pageable pageable) {
        return userRepository.findAllByDeletedFalse(pageable)
                .map(userMapper::toUserResponse);
    }

    @Override
    public UserResponse findByUUID(String id) {
        return userRepository.findById(id)
                .map(userMapper::toUserResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User with id" + id  + "Not Found"));
    }

    @Override
    public UserResponse updateUser(String id, UserRequest userRequest, int page, int size) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "User with id" + id  + "Not Found"));
        user.setUuid(UUID.randomUUID().toString());
        user.setUsername(userRequest.username());
        user.setGender(userRequest.gender());
        user.setEmail(userRequest.email());
        user.setPassword(userRequest.password());
        user.setPhoneNumber(userRequest.phoneNumber());
        user.setCity(userRequest.city());
        user.setStatus(userRequest.status());
        userRepository.save(user);

        return userMapper.toUserResponse(user);
    }

}
