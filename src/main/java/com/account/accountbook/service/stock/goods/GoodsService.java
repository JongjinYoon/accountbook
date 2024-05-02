package com.account.accountbook.service.stock.goods;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.account.accountbook.dto.stock.goods.GoodsDetailDto;
import com.account.accountbook.dto.stock.goods.GoodsDto;
import com.account.accountbook.dto.stock.goods.GoodsListDto;
import com.account.accountbook.entity.stock.goods.Goods;
import com.account.accountbook.entity.stock.goods.GoodsDetail;
import com.account.accountbook.repository.stock.goods.GoodsDetailRepository;
import com.account.accountbook.repository.stock.goods.GoodsRepository;
import com.account.accountbook.utils.StringUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Transactional
@RequiredArgsConstructor
@Service("goodsService")
public class GoodsService {
    
    @Autowired
    GoodsRepository goodsRepository;

    @Autowired
    GoodsDetailRepository goodsDetailRepository;

    StringUtil stringUtil;   

    public List<GoodsListDto> getList(HashMap<String, String> params) {
        List<GoodsListDto> result = goodsRepository.getGoodsList(params);
        return result;
    }

    // public List<GoodsDto> getList(HashMap<String, String> params) {
    //     List<Goods> goodsList = goodsRepository.getGoodsList(params);

    //     List<GoodsDto> goodsDtoList = new ArrayList<GoodsDto>();

    //     for(Goods temp: goodsList) {
    //         GoodsDto goodsDto = GoodsDto.of(temp);
    //         goodsDtoList.add(goodsDto);
    //     }

    //     return goodsDtoList;
    // }

    public GoodsDto getGoodsMaster(String goodsCode) {
        GoodsDto result = GoodsDto.of(goodsRepository.findByGoodsCode(goodsCode));

        return result;
    }

    public List<GoodsDetailDto> getGoodsDetail(String goodsCode) {
        List<GoodsDetail> goodsDetailList = goodsDetailRepository.findByGoodsCode(goodsCode);

        List<GoodsDetailDto> goodsDetailDtoList = new ArrayList<GoodsDetailDto>();

        for(GoodsDetail temp: goodsDetailList) {
            GoodsDetailDto goodsDetailDto = GoodsDetailDto.of(temp);
            goodsDetailDtoList.add(goodsDetailDto);
        }

        return goodsDetailDtoList;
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

    public int save(ObjectNode state) {
        int result = 0;

        ObjectMapper mapper = new ObjectMapper();   // JSON을 Object화 하기 위한 Jackson ObjectMapper 이용

        try {
            Goods masterForm = mapper.treeToValue(state.get("masterForm"), Goods.class);

            goodsRepository.save(masterForm);

            for(int i = 0; i < state.get("detailForm").size(); i++) {
                GoodsDetail detailForm = mapper.treeToValue(state.get("detailForm").get(i), GoodsDetail.class);

                detailForm.setGoodsCode(masterForm.getGoodsCode());

                detailForm.setGoodsDetailCode("S" + String.format("%02d", i + 1));

                goodsDetailRepository.save(detailForm);
            }

            result = 1;
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
            
        return result;
    }
}
