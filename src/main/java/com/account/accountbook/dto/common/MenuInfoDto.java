package com.account.accountbook.dto.common;

import org.modelmapper.ModelMapper;

import com.account.accountbook.entity.common.MenuInfo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MenuInfoDto {
    
    private int menuInfoPk;

    private int type;

    private String menuName;

    private String upperMenuCode;

    private String menuCode;
    
    private String link;

    private String userId;

    private String userName;

    private static ModelMapper modelMapper = new ModelMapper();

    public static MenuInfoDto of(MenuInfo menuInfo) {
        return modelMapper.map(menuInfo, MenuInfoDto.class);
    }
}
