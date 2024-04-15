package com.account.accountbook.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.account.accountbook.dto.GoodsDto;
import com.account.accountbook.entity.Goods;
import com.account.accountbook.repository.GoodsRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Transactional
@RequiredArgsConstructor
@Service("goodsService")
public class GoodsService {
    
    @Autowired
    GoodsRepository goodsRepository;

    public List<GoodsDto> getList() {

        List<Goods> goodsList = goodsRepository.findAll();
        List<GoodsDto> goodsDtoList = new ArrayList<GoodsDto>();
        for(Goods temp: goodsList) {
            GoodsDto goodsDto = GoodsDto.of(temp);
            goodsDtoList.add(goodsDto);
        }

        return goodsDtoList;
    }

    public List<GoodsDto> getListParam(HashMap<String, String> params) {

        List<Goods> goodsList = goodsRepository.findByTest(params);
        System.out.println("goodsList : " + goodsList);
        List<GoodsDto> goodsDtoList = new ArrayList<GoodsDto>();
        for(Goods temp: goodsList) {
            System.out.println("temp : " + temp);
            GoodsDto goodsDto = GoodsDto.of(temp);
            goodsDtoList.add(goodsDto);
        }

        return goodsDtoList;
    }

    public int save() {        
        String[] arr = {"종이", "고무", "플라스틱", "비닐"};
        for(int i = 0; i < 100; i++) {
            int per = (int)(Math.random() * 12);
            int arrIndex = (int)(Math.random() * 4);
            String parts = Double.toString((int)Math.round((Math.random() * 301)));
            String barcode = Double.toString((int)Math.round(Math.random() * 1000000) + 1000000);
            String calPri = Double.toString((int)Math.round(Math.random() * 100) + 100);
            String salePri = Double.toString((int)Math.round(Math.random() * 1000) + 1000);
            parts = parts.substring(0, parts.length()-2);
            barcode = barcode.substring(0, barcode.length()-2);
            calPri = calPri.substring(0, calPri.length()-2);
            salePri = salePri.substring(0, salePri.length()-2);
            Goods goods = new Goods("상품" + i, "202404", "대한민국", arr[arrIndex], parts, barcode, calPri, per + "%", salePri, "admin", "admin");          
            goodsRepository.save(goods);
        }

        return 1;
    }
}
