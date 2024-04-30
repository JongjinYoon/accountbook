package com.account.accountbook.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.account.accountbook.dto.GoodsDto;
import com.account.accountbook.entity.Goods;
import com.account.accountbook.repository.GoodsRepository;
import com.querydsl.core.Tuple;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Transactional
@RequiredArgsConstructor
@Service("goodsService")
public class GoodsService {
    
    @Autowired
    GoodsRepository goodsRepository;    

    public List<GoodsDto> getList(HashMap<String, String> params) {
        List<GoodsDto> result = goodsRepository.getGoodsList(params);
        return result;
    }

    public int save() {        
        
        return 1;
    }
}
