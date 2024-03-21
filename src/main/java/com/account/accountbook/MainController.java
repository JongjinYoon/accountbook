package com.account.accountbook;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {
    
    @GetMapping("/api/menuList/topMenu")
    public List<String> getTopMenuList() {
        List<String> topMenuList =  new ArrayList<>();

        topMenuList.add("매입관리");
        topMenuList.add("매출관리");
        topMenuList.add("재고관리");

        return topMenuList;
    }
}
