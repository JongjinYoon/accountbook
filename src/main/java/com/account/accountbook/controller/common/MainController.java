package com.account.accountbook.controller.common;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.account.accountbook.dto.common.MenuInfoDto;
import com.account.accountbook.service.common.MainService;

@RestController
@RequestMapping(value = "/main")
public class MainController {
    
    @Autowired
    MainService mainService;

    @GetMapping("/menuList/menuInfo")
    public List<MenuInfoDto> getMenuList(@RequestParam("type")int type) {
        List<MenuInfoDto> menuList = mainService.getMenuInfo(type);
        
        return menuList;
    }
}
