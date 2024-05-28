package com.account.accountbook.controller.common;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.account.accountbook.dto.common.BookmarkMenuDto;
import com.account.accountbook.dto.common.BookmarkMenuListDto;
import com.account.accountbook.dto.etc.menu.MenuListDto;
import com.account.accountbook.service.common.MainService;
import com.account.accountbook.utils.CommonUtils;
import com.fasterxml.jackson.databind.node.ObjectNode;

@RestController
@RequestMapping(value = "/main")
public class MainController {
    
    @Autowired
    MainService mainService;

    @GetMapping("/menu/menuList")
    public List<MenuListDto> getMenuList(@RequestParam HashMap<String, String> params) {
        List<MenuListDto> menuList = mainService.getMenuList(params);
        
        return menuList;
    }

    @GetMapping("/bookmark/bookmarkMenuList")
    public List<BookmarkMenuListDto> getBookmarkMenuList(@RequestParam HashMap<String, String> params) {
        List<BookmarkMenuListDto> bookmarkMenuList = mainService.getBookmarkMenuList(params);
        
        return bookmarkMenuList;
    }

    @PostMapping("/bookmark/setBookmark")
    public void setBookmark(@RequestBody BookmarkMenuDto param) {   
        String result = mainService.setBookmark(param); 

        //return CommonUtils.getHttpResponseEntity(result);
    }
}
