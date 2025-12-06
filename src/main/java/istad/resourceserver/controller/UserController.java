package istad.resourceserver.controller;

import istad.resourceserver.dto.UserRequest;
import istad.resourceserver.dto.UserResponse;
import istad.resourceserver.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    @PostMapping("/create")
    public UserResponse createUser(@RequestBody UserRequest userRequest) {
        return userService.createUser(userRequest);
    }

    @PatchMapping("/update/{id}")
    public UserResponse updateUser(
            @PathVariable("id") String id,
            @RequestBody UserRequest userRequest,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "25") int size
    ) {
        return userService.updateUser(id, userRequest, page, size);
    }

    @GetMapping
    public ResponseEntity<Page<UserResponse>> findAll(
            @PageableDefault(size = 10, sort = "createdAt") Pageable pageable){
        Page<UserResponse> products = userService.findAll(pageable);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<UserResponse> findByUUID(@PathVariable String uuid) {
        UserResponse response = userService.findByUUID(uuid);
        return ResponseEntity.ok(response);
    }

}
