package com.example.liblary_menagment.mapper;

import com.example.liblary_menagment.dto.UserDto;
import com.example.liblary_menagment.dto.UserDtoIU;
import com.example.liblary_menagment.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDto userToDto(User user);

    User dtoToUser(UserDto dto);

    User dtoIuToUser(UserDtoIU dtoIU);
}
