package com.account.accountbook.dto.common;

import org.modelmapper.ModelMapper;

import com.account.accountbook.entity.common.User;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {
    
    private int userTbPk;

    private String userId;

    private String userPwd;

    private String userName;

    private static ModelMapper modelMapper = new ModelMapper();

    public static UserDto of(User user) {
        return modelMapper.map(user, UserDto.class);
    }
}
