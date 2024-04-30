package com.account.accountbook.repository;

import java.util.HashMap;
import java.util.List;

import com.account.accountbook.dto.GoodsDto;

public interface GoodsCustomRepository {    

    public List<GoodsDto> getGoodsList(HashMap<String, String> params);

    public Long getBarcodeSeq(String productCode);
}
