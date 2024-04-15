package com.account.accountbook.repository;

import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.account.accountbook.entity.Goods;
import com.account.accountbook.entity.QGoods;
import com.querydsl.jpa.impl.JPAQueryFactory;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
@Transactional
public class GoodsCustomRepositoryImpl implements GoodsCustomRepository {
    
    private final JPAQueryFactory jpaQueryFactory;

    @Override
    public List<Goods> findByTest(HashMap<String, String> params) {
        QGoods goods = QGoods.goods;
        System.out.println("goodsName : " + params.get("goodsName"));
        return jpaQueryFactory.selectFrom(goods)
            .where(goods.goodsName.eq(params.get("goodsName")))
            .fetch();
    }
}
