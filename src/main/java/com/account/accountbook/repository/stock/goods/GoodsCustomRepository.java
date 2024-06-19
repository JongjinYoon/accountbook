package com.account.accountbook.repository.stock.goods;

import java.util.HashMap;
import java.util.List;

import com.account.accountbook.dto.stock.goods.GoodsListDto;

public interface GoodsCustomRepository {    

    public List<GoodsListDto> getGoodsList(HashMap<String, String> params);

    public Long getBarcodeSeq(String productCode);

    public String validateGoodsCode(String goodsCode);

    public Long validatebarcode(Long barcode);
}
