package com.account.accountbook.controller.common;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.account.accountbook.dto.etc.menu.MenuDto;
import com.account.accountbook.service.common.MainService;

@RestController
@RequestMapping(value = "/main")
public class MainController {
    
    @Autowired
    MainService mainService;

    @GetMapping("/menuList/menuInfo")
    public List<MenuDto> getMenuList(@RequestParam("type")int type) {
        List<MenuDto> menuList = mainService.getMenuInfo(type);
        
        return menuList;
    }
}
