package com.account.accountbook.controller;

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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.account.accountbook.dto.CodeDto;
import com.account.accountbook.dto.GoodsDto;
import com.account.accountbook.entity.Code;
import com.account.accountbook.entity.Goods;
import com.account.accountbook.service.CommonService;
import com.account.accountbook.service.GoodsService;
import com.account.accountbook.service.JwtService;

@RestController
@RequestMapping(value = "/common")
public class CommonController {

    @Autowired
    CommonService commonService;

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

    // @SuppressWarnings("rawtypes")
    // @GetMapping("/getList")
    // public ResponseEntity getList(@RequestParam HashMap<String, String> params) {
    //     List<GoodsDto> goodsList = goodsService.getList(params);
    //     return new ResponseEntity<>(goodsList, HttpStatus.OK);
    // }

    @SuppressWarnings("rawtypes")
    @GetMapping("/getCode")
    public ResponseEntity getCode(@RequestParam HashMap<String, String> params) {
        List<CodeDto> codeList = commonService.getCode(params);
        return new ResponseEntity<>(codeList, HttpStatus.OK);
    }

    @SuppressWarnings("rawtypes")
    @GetMapping("/getCodeDetail")
    public ResponseEntity getCodeDetail(@RequestParam HashMap<String, String> params) {
        System.out.println(params.get("upperCode"));
        System.out.println(params.get("code"));
        CodeDto code = commonService.getCodeDetail(params);
        return new ResponseEntity<>(code, HttpStatus.OK);
    }

    @SuppressWarnings("rawtypes")
    @GetMapping("/getUpperCode")
    public ResponseEntity getUpperCode() {
        List<CodeDto> upperCodeList = commonService.getUpperCode();
        return new ResponseEntity<>(upperCodeList, HttpStatus.OK);
    }

    @SuppressWarnings("rawtypes")
    @GetMapping("/getItemCode")
    public ResponseEntity getItemCode() {
        List<CodeDto> upperCodeList = commonService.getItemCode();
        return new ResponseEntity<>(upperCodeList, HttpStatus.OK);
    }
    

    @PostMapping("/registCode")
    public ResponseEntity save(@RequestBody Code code) { 
        int result = commonService.save(code); 
        if(result > 0) return new ResponseEntity<>(result, HttpStatus.OK);

        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    
    @PostMapping("/deleteCode")
    public ResponseEntity delete(@RequestBody Code code) { 
        int result = commonService.delete(code); 
        if(result > 0) return new ResponseEntity<>(result, HttpStatus.OK);

        return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
    }

    @PostMapping("/deleteAll")
    public ResponseEntity deleteAll(@RequestBody List<Code> codeList) { 
        int result = commonService.deleteAll(codeList); 

        if(result > 0) return new ResponseEntity<>(result, HttpStatus.OK);
 
        return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);        
    }
}
