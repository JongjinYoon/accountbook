package com.account.accountbook.repository.stock.goods;


import org.springframework.data.jpa.repository.JpaRepository;

import com.account.accountbook.entity.stock.goods.Goods;

public interface GoodsRepository extends JpaRepository<Goods, String>, GoodsCustomRepository {
    Goods findByGoodsCode(String goodsCode);

    void deleteByGoodsCode(String goodsCode);
}
