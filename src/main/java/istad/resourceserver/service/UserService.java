package istad.resourceserver.service;

import istad.resourceserver.dto.UserRequest;
import istad.resourceserver.dto.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    UserResponse createUser(UserRequest userRequest);
    Page<UserResponse> findAll(Pageable pageable);
    UserResponse findByUUID(String id);
    UserResponse updateUser( String id, UserRequest userRequest, int page, int size);
}
