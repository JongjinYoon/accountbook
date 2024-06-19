package com.account.accountbook.controller.stock.goods;

import java.util.HashMap;
import java.util.List;

import org.hibernate.mapping.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.account.accountbook.dto.stock.goods.GoodsDetailDto;
import com.account.accountbook.dto.stock.goods.GoodsDetailListDto;
import com.account.accountbook.dto.stock.goods.GoodsDto;
import com.account.accountbook.dto.stock.goods.GoodsListDto;
import com.account.accountbook.service.common.JwtService;
import com.account.accountbook.service.stock.goods.GoodsService;
import com.account.accountbook.utils.CommonUtils;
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

    @GetMapping("/validate")
    public ResponseEntity validate(@RequestParam("goodsCode") String goodsCode, @RequestParam("barcode") Long barcode) {
        HashMap<String, String> result = goodsService.validate(goodsCode, barcode);

        return new ResponseEntity<>(result, HttpStatus.OK);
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

        return CommonUtils.getHttpResponseEntity(result);
    }

    @PostMapping("/deleteGoods")
    public ResponseEntity delete(@RequestBody GoodsDto goods) { 
        String result = goodsService.delete(goods); 

        return CommonUtils.getHttpResponseEntity(result);
    }

    @PostMapping("/deleteRow")
    public ResponseEntity deleteRow(@RequestBody GoodsDetailDto goodsDetail) { 
        String result = goodsService.deleteRow(goodsDetail); 

        return CommonUtils.getHttpResponseEntity(result);
    }

    @PostMapping("/deleteAll")
    public ResponseEntity deleteAll(@RequestBody List<GoodsDto> goodsList) { 
        String result = goodsService.deleteAll(goodsList); 

        return CommonUtils.getHttpResponseEntity(result);       
    }
}
