package com.account.accountbook.dto.etc.menu;

import org.modelmapper.ModelMapper;

import com.account.accountbook.entity.etc.menu.Menu;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MenuListDto {
    
    private int menuTbPk;

    private int type;

    private String typeName;

    private String menuName;

    private String upperMenuCode;

    private String upperMenuCodeName;

    private String menuCode;
    
    private String link;

    private String userId;

    private String userName;

    private String useYn;

    private static ModelMapper modelMapper = new ModelMapper();

    public static MenuListDto of(Menu menuInfo) {
        return modelMapper.map(menuInfo, MenuListDto.class);
    }
}
