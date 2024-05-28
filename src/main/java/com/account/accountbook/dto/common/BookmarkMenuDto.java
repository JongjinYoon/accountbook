package com.account.accountbook.dto.common;

import org.modelmapper.ModelMapper;

import com.account.accountbook.entity.common.User;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookmarkMenuDto {

    private int bookmarkMenuTbPk;

    private int userTbPk;

    private String userId;

    private int menuTbPk;

    private String upperMenuCode;

    private String menuCode;

    private int sort;

    private static ModelMapper modelMapper = new ModelMapper();

    public static BookmarkMenuDto of(User user) {
        return modelMapper.map(user, BookmarkMenuDto.class);
    }
}
