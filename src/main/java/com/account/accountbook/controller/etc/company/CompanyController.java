package com.account.accountbook.controller.etc.company;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.account.accountbook.dto.etc.company.CompanyDto;
import com.account.accountbook.service.common.JwtService;
import com.account.accountbook.service.etc.company.CompanyService;
import com.account.accountbook.utils.CommonUtils;

@RestController
@SuppressWarnings("rawtypes")
@RequestMapping(value = "/etc/company")
public class CompanyController {

    @Autowired
    CompanyService companyService;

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

    @GetMapping("/getCompanyList")
    public ResponseEntity getCompanyList(@RequestParam HashMap<String, String> params) {
        List<CompanyDto> companyList = companyService.getCompanyList(params);

        return new ResponseEntity<>(companyList, HttpStatus.OK);
    }

    // @GetMapping("/getCompanyDetail")
    // public ResponseEntity getCodeDetail(@RequestParam HashMap<String, String> params) {
    //     CodeDto code = commonService.getCompanyDetail(params);

    //     return new ResponseEntity<>(code, HttpStatus.OK);
    // }

    // @GetMapping("/getUpperCode")
    // public ResponseEntity getUpperCode(@RequestParam("upperCode") String upperCode) {
    //     List<CodeDto> upperCodeList = commonService.getUpperCode(upperCode);

    //     return new ResponseEntity<>(upperCodeList, HttpStatus.OK);
    // }

    // @PostMapping("/registCompany")
    // public ResponseEntity save(@RequestBody CodeDto code) { 
    //     String result = commonService.save(code); 

    //     return CommonUtils.getHttpResponseEntity(result);
    // }
    
    // @PostMapping("/deleteCompany")
    // public ResponseEntity delete(@RequestBody CodeDto code) { 
    //     String result = commonService.delete(code); 

    //     return CommonUtils.getHttpResponseEntity(result);
    // }

    @PostMapping("/deleteAll")
    public ResponseEntity deleteAll(@RequestBody List<CompanyDto> companyList) { 
        String result = companyService.deleteAll(companyList); 

        return CommonUtils.getHttpResponseEntity(result);     
    }
}
