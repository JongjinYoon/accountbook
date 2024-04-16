package com.account.accountbook.repository;

import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.account.accountbook.entity.Goods;
import com.account.accountbook.entity.QGoods;
import com.account.accountbook.utils.QUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQueryFactory;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
@Transactional
public class GoodsCustomRepositoryImpl implements GoodsCustomRepository {
    
    private final JPAQueryFactory jpaQueryFactory;

    @Override
    public List<Goods> findByParams(HashMap<String, String> params) {
        QGoods goods = QGoods.goods;
        Predicate goodsNamePredicate = QUtils.contains(QGoods.goods.goodsName, params.get("goodsName"));
        Predicate manufactureDatePredicate = QUtils.contains(QGoods.goods.manufactureDate, params.get("manufactureDate"));
        Predicate texturePredicate = QUtils.contains(QGoods.goods.texture, params.get("texture"));

        return jpaQueryFactory.selectFrom(goods)
            .where(goodsNamePredicate, manufactureDatePredicate, texturePredicate)
            .fetch();
    }
}
