package com.account.accountbook.repository.stock.goods;

import java.util.HashMap;
import java.util.List;

import com.account.accountbook.dto.stock.goods.GoodsDto;

public interface GoodsCustomRepository {    

    public List<GoodsDto> getGoodsList(HashMap<String, String> params);

    public Long getBarcodeSeq(String productCode);
}
