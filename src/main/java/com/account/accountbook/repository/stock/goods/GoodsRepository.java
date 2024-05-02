package com.account.accountbook.repository.stock.goods;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.account.accountbook.entity.stock.goods.Goods;

public interface GoodsRepository extends JpaRepository<Goods, Integer>, GoodsCustomRepository {
    Goods findByGoodsCode(String goodsCode);
    //List<Goods> findByGoodsCode(String goodsCode);
}
