package istad.resourceserver.mapper;

import istad.resourceserver.domain.User;
import istad.resourceserver.dto.UserResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toUserResponse(User user);
}
