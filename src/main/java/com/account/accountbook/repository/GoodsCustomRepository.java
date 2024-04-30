package com.account.accountbook.repository;

import java.util.HashMap;
import java.util.List;

import com.account.accountbook.dto.GoodsDto;
import com.account.accountbook.entity.Goods;
import com.querydsl.core.Tuple;

public interface GoodsCustomRepository {    

    public List<GoodsDto> getGoodsList(HashMap<String, String> params); 
}
