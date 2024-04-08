package com.account.accountbook.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.account.accountbook.dto.GoodsDto;
import com.account.accountbook.dto.MenuInfoDto;
import com.account.accountbook.entity.Goods;
import com.account.accountbook.service.GoodsService;

@RestController
@RequestMapping(value = "/goods")
public class GoodsController {

    @Autowired
    GoodsService goodsService;

    @GetMapping("/getList")
    public List<GoodsDto> getList() {
        return goodsService.getList();
    }

    @PostMapping("/regist")
    public int save() {        
        return goodsService.save();
    }
}
