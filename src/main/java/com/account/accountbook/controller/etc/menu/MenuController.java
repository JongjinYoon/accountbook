package com.account.accountbook.controller.etc.menu;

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

import com.account.accountbook.dto.etc.menu.MenuDto;
import com.account.accountbook.dto.etc.menu.MenuListDto;
import com.account.accountbook.service.common.JwtService;
import com.account.accountbook.service.etc.menu.MenuService;
import com.account.accountbook.utils.CommonUtils;

@RestController
@SuppressWarnings("rawtypes")
@RequestMapping(value = "/etc/menu")
public class MenuController {

    @Autowired
    MenuService menuService;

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

    @GetMapping("/getMenuList")
    public ResponseEntity getMenuList(@RequestParam HashMap<String, String> params) {
        List<MenuListDto> menuList = menuService.getMenuList(params);

        return new ResponseEntity<>(menuList, HttpStatus.OK);
    }

    @GetMapping("/getMenuDetail")
    public ResponseEntity getMenuDetail(@RequestParam HashMap<String, String> params) {
        MenuDto menu = menuService.getMenuDetail(params);

        return new ResponseEntity<>(menu, HttpStatus.OK);
    }

    @GetMapping("/getUpperMenuCode")
    public ResponseEntity getUpperMenuCode(@RequestParam("upperMenuCode") String upperMenuCode) {
        List<MenuDto> upperMenuCodeList = menuService.getUpperMenuCode(upperMenuCode);

        return new ResponseEntity<>(upperMenuCodeList, HttpStatus.OK);
    }

    @PostMapping("/registMenu")
    public ResponseEntity save(@RequestBody MenuDto menu) { 
        String result = menuService.save(menu); 

        return CommonUtils.getHttpResponseEntity(result);
    }
    
    @PostMapping("/deleteMenu")
    public ResponseEntity delete(@RequestBody MenuDto menu) { 
        String result = menuService.delete(menu); 

        return CommonUtils.getHttpResponseEntity(result);
    }

    @PostMapping("/deleteAll")
    public ResponseEntity deleteAll(@RequestBody List<MenuListDto> menuList) {
        String result = menuService.deleteAll(menuList); 

        return CommonUtils.getHttpResponseEntity(result);
    }
}
