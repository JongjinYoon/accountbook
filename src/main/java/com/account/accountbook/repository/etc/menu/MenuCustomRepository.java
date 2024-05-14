package com.account.accountbook.repository.etc.menu;

import java.util.HashMap;
import java.util.List;

import org.springframework.web.bind.annotation.RequestParam;

import com.account.accountbook.dto.etc.menu.MenuListDto;

public interface MenuCustomRepository { 
    public List<MenuListDto> getMenuList(@RequestParam HashMap<String, String> params);
}
