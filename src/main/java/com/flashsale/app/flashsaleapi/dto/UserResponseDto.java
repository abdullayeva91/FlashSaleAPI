package com.flashsale.app.flashsaleapi.dto;

import com.flashsale.app.flashsaleapi.enums.RoleType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class UserResponseDto {
    private Long id;

    private String userName;
    private String email;
    private String password;


    @Enumerated(EnumType.STRING)
    private RoleType role;
}
