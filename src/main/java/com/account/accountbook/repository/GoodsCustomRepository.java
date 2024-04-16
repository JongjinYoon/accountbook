package com.account.accountbook.repository;

import java.util.HashMap;
import java.util.List;

import com.account.accountbook.entity.Goods;

public interface GoodsCustomRepository {    

    public List<Goods> findByParams(HashMap<String, String> params); 
}
