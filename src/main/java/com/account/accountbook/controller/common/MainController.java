package com.account.accountbook.controller.common;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.account.accountbook.dto.common.FavoriteMenuListDto;
import com.account.accountbook.dto.etc.menu.MenuListDto;
import com.account.accountbook.service.common.MainService;

@RestController
@RequestMapping(value = "/main")
public class MainController {
    
    @Autowired
    MainService mainService;

    @GetMapping("/menuList/menuInfo")
    public List<MenuListDto> getMenuList(@RequestParam HashMap<String, String> params) {
        List<MenuListDto> menuList = mainService.getMenuList(params);
        
        return menuList;
    }

    @GetMapping("/menuList/favoriteMenuList")
    public List<FavoriteMenuListDto> getFavoriteMenuList(@RequestParam HashMap<String, String> params) {
        List<FavoriteMenuListDto> favoriteMenuList = mainService.getFavoriteMenuList(params);
        
        return favoriteMenuList;
    }
}
