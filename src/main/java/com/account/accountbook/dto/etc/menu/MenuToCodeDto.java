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
public class MenuToCodeDto {
    private String codeName;

    private String code;

    private static ModelMapper modelMapper = new ModelMapper();

    public static MenuListDto of(Menu menuInfo) {
        return modelMapper.map(menuInfo, MenuListDto.class);
    }
}
