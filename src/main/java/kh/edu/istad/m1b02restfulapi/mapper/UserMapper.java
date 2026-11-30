package kh.edu.istad.m1b02restfulapi.mapper;

import kh.edu.istad.m1b02restfulapi.dto.UserCreateRequest;
import kh.edu.istad.m1b02restfulapi.dto.UserRespone;
import kh.edu.istad.m1b02restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.m1b02restfulapi.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel="spring")
public interface UserMapper {
    UserRespone mapUserToUserRespone(User user);

    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void mapUserUpdateRequestToUser(
            UserUpdateRequest userUpdateRequest,
            @MappingTarget User user
    );
}
