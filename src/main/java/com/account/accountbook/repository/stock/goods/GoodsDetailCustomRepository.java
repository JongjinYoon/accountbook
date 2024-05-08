package com.account.accountbook.repository.stock.goods;

import java.util.List;

import com.account.accountbook.dto.stock.goods.GoodsDetailListDto;

public interface GoodsDetailCustomRepository {    

    public List<GoodsDetailListDto> getGoodsDetailList(String productCode, String subCompanyCode, String goodsCode);

    public String getMaxGoodsDetailCode(String goodsCode);
}
