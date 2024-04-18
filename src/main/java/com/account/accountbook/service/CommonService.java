package com.account.accountbook.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.orm.jpa.JpaSystemException;
import org.springframework.stereotype.Service;

import com.account.accountbook.dto.GoodsDto;
import com.account.accountbook.entity.Code;
import com.account.accountbook.entity.Goods;
import com.account.accountbook.repository.CodeRepository;
import com.account.accountbook.repository.GoodsRepository;
import com.querydsl.jpa.JPAExpressions;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Transactional
@RequiredArgsConstructor
@Service("commonService")
public class CommonService {
    
    @Autowired
    CodeRepository codeRepository;    

    // public List<GoodsDto> getList(HashMap<String, String> params) {

    //     List<Goods> goodsList = goodsRepository.findByParams(params);
    //     List<GoodsDto> goodsDtoList = new ArrayList<GoodsDto>();
    //     for(Goods temp: goodsList) {
    //         GoodsDto goodsDto = GoodsDto.of(temp);
    //         goodsDtoList.add(goodsDto);
    //     }

    //     return goodsDtoList;
    // }

    public int save(Code code) {
        int result = 0;
        try {
            codeRepository.save(code);
            result = 1;
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        
        return result;
    }
}
