package com.example.library2.mapper;

import com.example.library2.dto.UserDto;
import com.example.library2.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(UserDto dto);
}
