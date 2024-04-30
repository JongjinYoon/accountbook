package com.account.accountbook.repository.goods;

import org.springframework.data.jpa.repository.JpaRepository;

import com.account.accountbook.entity.goods.Goods;

public interface GoodsRepository extends JpaRepository<Goods, Integer>, GoodsCustomRepository {
    
}
