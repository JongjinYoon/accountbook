package com.account.accountbook.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.account.accountbook.entity.MenuInfo;
import com.account.accountbook.repository.MenuInfoRepository;

@RestController
public class MainController {
    
    @Autowired
    MenuInfoRepository menuInfoRepository;

    @GetMapping("/api/menuList/topMenu")
    public List<MenuInfo> getTopMenuList() {
        List<MenuInfo> menuList = menuInfoRepository.findAll();

        return menuList;
    }
}
