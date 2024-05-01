package com.account.accountbook.controller.stock.goods;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.account.accountbook.dto.stock.goods.GoodsDto;
import com.account.accountbook.entity.stock.goods.Goods;
import com.account.accountbook.service.common.JwtService;
import com.account.accountbook.service.stock.goods.GoodsService;

@RestController
@RequestMapping(value = "/goods")
public class GoodsController {

    @Autowired
    GoodsService goodsService;

    @Autowired
    JwtService jwtService;

    // @SuppressWarnings("rawtypes")
    // @GetMapping("/getList")
    // public ResponseEntity getList(@RequestBody Goods goods, @CookieValue(value = "token", required = false) String token) {
    //     System.out.println(goods.getGoodsName());
    //     if (!jwtService.isValid(token)) {
    //         throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
    //     }
    //     List<GoodsDto> goodsList = goodsService.getList();
    //     return new ResponseEntity<>(goodsList, HttpStatus.OK);
    // } //로그인 풀면 그때 이 코드 쓰면됨

    @SuppressWarnings("rawtypes")
    @GetMapping("/getList")
    public ResponseEntity getList(@RequestParam HashMap<String, String> params) {
        List<GoodsDto> goodsList = goodsService.getList(params);
        return new ResponseEntity<>(goodsList, HttpStatus.OK);
    }

    @SuppressWarnings("rawtypes")
    @GetMapping("/getBarcodeSeq")
    public ResponseEntity getBarcodeSeq(@RequestParam("productCode") String productCode) {
        String getBarcodeSeq = goodsService.getBarcodeSeq(productCode);
        return new ResponseEntity<>(getBarcodeSeq, HttpStatus.OK);
    }
    

    @PostMapping("/regist")
    public int save() {        
        return goodsService.save();
    }
}
