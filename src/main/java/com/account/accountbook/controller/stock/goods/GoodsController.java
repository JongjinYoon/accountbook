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

import com.account.accountbook.dto.stock.goods.GoodsDetailDto;
import com.account.accountbook.dto.stock.goods.GoodsDetailListDto;
import com.account.accountbook.dto.stock.goods.GoodsDto;
import com.account.accountbook.dto.stock.goods.GoodsListDto;
import com.account.accountbook.entity.etc.code.Code;
import com.account.accountbook.entity.stock.goods.Goods;
import com.account.accountbook.entity.stock.goods.GoodsDetail;
import com.account.accountbook.service.common.JwtService;
import com.account.accountbook.service.stock.goods.GoodsService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.node.ObjectNode;

@RestController
@SuppressWarnings("rawtypes")
@RequestMapping(value = "/stock/goods")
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

    @GetMapping("/getList")
    public ResponseEntity getList(@RequestParam HashMap<String, String> params) {
        List<GoodsListDto> goodsList = goodsService.getList(params);

        return new ResponseEntity<>(goodsList, HttpStatus.OK);
    }

    @GetMapping("/getGoodsDetail")
    public ResponseEntity getGoodsDetail(@RequestParam("goodsCode") String goodsCode) {
        GoodsDto goodsMaster = goodsService.getGoodsMaster(goodsCode);

        List<GoodsDetailDto> goodsDetail = goodsService.getGoodsDetail(goodsCode);

        HashMap<String, Object> result = new HashMap<String, Object>();

        result.put("masterForm", goodsMaster);

        result.put("detailForm", goodsDetail);

        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/getGoodsModal")
    public ResponseEntity getGoodsModal(
        @RequestParam("productCode") String productCode, 
        @RequestParam("subCompanyCode") String subCompanyCode,
        @RequestParam("goodsCode") String goodsCode) {

        List<GoodsDetailListDto> goodsDetailList = goodsService.getGoodsModal(productCode, subCompanyCode, goodsCode);

        return new ResponseEntity<>(goodsDetailList, HttpStatus.OK);
    }

    @GetMapping("/getBarcodeSeq")
    public ResponseEntity getBarcodeSeq(@RequestParam("productCode") String productCode) {
        String getBarcodeSeq = goodsService.getBarcodeSeq(productCode);

        return new ResponseEntity<>(getBarcodeSeq, HttpStatus.OK);
    }

    @PostMapping("/regist")
    public ResponseEntity save(@RequestBody ObjectNode state) {   
        String result = goodsService.save(state); 

        if(result != "") return new ResponseEntity<>(result, HttpStatus.OK);
        
        return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
    }

    @PostMapping("/deleteRow")
    public ResponseEntity deleteRow(@RequestBody GoodsDetail goodsDetail) { 
        String result = goodsService.deleteRow(goodsDetail); 

        if(result != "") return new ResponseEntity<>(result, HttpStatus.OK);

        return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
    }

    @PostMapping("/deleteAll")
    public ResponseEntity deleteAll(@RequestBody List<Goods> goodsList) { 
        String result = goodsService.deleteAll(goodsList); 

        if(result != "") return new ResponseEntity<>(result, HttpStatus.OK);
 
        return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);        
    }
}
