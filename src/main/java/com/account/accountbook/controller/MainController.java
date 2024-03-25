package com.account.accountbook.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.account.accountbook.dto.MenuInfoDto;
import com.account.accountbook.entity.MenuInfo;
import com.account.accountbook.service.MainService;

@RestController
public class MainController {
    
    @Autowired
    MainService mainService;

    @GetMapping("/api/menuList/menuInfo")
    public List<MenuInfoDto> getMenuList() {
        List<MenuInfoDto> menuList = mainService.getMenuInfo();

        return menuList;
    }
}
