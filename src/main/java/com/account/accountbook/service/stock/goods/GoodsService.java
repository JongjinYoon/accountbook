package com.account.accountbook.service.stock.goods;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.account.accountbook.dto.stock.goods.GoodsDto;
import com.account.accountbook.repository.stock.goods.GoodsRepository;
import com.account.accountbook.utils.StringUtil;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Transactional
@RequiredArgsConstructor
@Service("goodsService")
public class GoodsService {
    
    @Autowired
    GoodsRepository goodsRepository;

    StringUtil stringUtil;   

    public List<GoodsDto> getList(HashMap<String, String> params) {
        List<GoodsDto> result = goodsRepository.getGoodsList(params);
        return result;
    }

    public String getBarcodeSeq(String productCode) {
        Long result = goodsRepository.getBarcodeSeq(productCode);
        String seq = "";

        if(result == null) {
            seq = "0000";
        } else {
            result = result + 1;
            seq = result.toString().substring(9, 13);
        }
        
        return seq;
    }

    public int save() {        
        
        return 1;
    }
}
