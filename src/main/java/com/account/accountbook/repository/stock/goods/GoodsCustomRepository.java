package com.account.accountbook.repository.stock.goods;

import java.util.HashMap;
import java.util.List;

import com.account.accountbook.dto.stock.goods.GoodsDto;
import com.account.accountbook.dto.stock.goods.GoodsListDto;
import com.account.accountbook.entity.stock.goods.Goods;

public interface GoodsCustomRepository {    

    public List<GoodsListDto> getGoodsList(HashMap<String, String> params);

    //public List<Goods> getGoodsList(HashMap<String, String> params);

    public Long getBarcodeSeq(String productCode);
}
