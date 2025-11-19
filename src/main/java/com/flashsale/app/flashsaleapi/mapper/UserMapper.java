package com.flashsale.app.flashsaleapi.mapper;

import com.flashsale.app.flashsaleapi.dto.UserRequestDto;
import com.flashsale.app.flashsaleapi.dto.UserResponseDto;
import com.flashsale.app.flashsaleapi.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {


     User toEntity (UserRequestDto userDto);
     UserResponseDto toDto (User user);

}
