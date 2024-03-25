package com.account.accountbook.dto;

import org.modelmapper.ModelMapper;

import com.account.accountbook.entity.MenuInfo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MenuInfoDto {
    
    private int menu_info_pk;

    private int type;

    private String menu_name;

    private String upper_menu_code;

    private String menu_code;

    private static ModelMapper modelMapper = new ModelMapper();

    public static MenuInfoDto of(MenuInfo menuInfo) {
        return modelMapper.map(menuInfo, MenuInfoDto.class);
    }
}
