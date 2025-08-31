package net.javaguides.springboot.mapper;

import net.javaguides.springboot.dto.UserDto;
import net.javaguides.springboot.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")  // Add this
public interface AutoUserMapper {
    // Remove the static MAPPER instance
    UserDto userToUserDto(User user);
    User userDtoToUser(UserDto userDto);
}