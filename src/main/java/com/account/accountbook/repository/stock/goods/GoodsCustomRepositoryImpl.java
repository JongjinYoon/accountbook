package com.account.accountbook.repository.stock.goods;

import java.util.HashMap;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.account.accountbook.dto.stock.goods.GoodsDto;
import com.account.accountbook.dto.stock.goods.GoodsListDto;
import com.account.accountbook.entity.common.QCode;
import com.account.accountbook.entity.goods.QGoods;
import com.account.accountbook.entity.stock.goods.Goods;
import com.account.accountbook.utils.QUtils;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
@Transactional
public class GoodsCustomRepositoryImpl implements GoodsCustomRepository {
    
    private final JPAQueryFactory jpaQueryFactory;
    QGoods goods = QGoods.goods;
    QCode code = QCode.code1;

    @Override
    public List<GoodsListDto> getGoodsList(HashMap<String, String> params) {
        Predicate goodsNamePredicate = QUtils.contains(QGoods.goods.goodsName, params.get("goodsName"));
        Predicate manufactureDatePredicate = QUtils.contains(QGoods.goods.manufactureDate, params.get("manufactureDate"));

        List<GoodsListDto> result = jpaQueryFactory
            .select(Projections
                    .fields(GoodsListDto.class,
                            goods.goodsCode,
                            goods.goodsName,
                            goods.manufactureDate,
                            ExpressionUtils
                            .as(JPAExpressions
                                .select(code.codeName)
                                .from(code)
                                .where(code.code.eq(goods.productCode)),"productCodeName"),                            
                            goods.configPackage,
                            ExpressionUtils
                            .as(JPAExpressions
                                .select(code.codeName)
                                .from(code)
                                .where(code.code.eq(goods.mainCompanyCode)),"mainCompanyCodeName"),
                            goods.designCnt,
                            goods.totalProdCnt,
                            goods.totalProdPrice
                    ))
            .from(goods)
            .where(goodsNamePredicate, manufactureDatePredicate, goods.useYn.eq("Y"))
            .fetch();

        return result;
    }

    // @Override
    // public List<Goods> getGoodsList(HashMap<String, String> params) {
    //     Predicate goodsNamePredicate = QUtils.contains(QGoods.goods.goodsName, params.get("goodsName"));
    //     Predicate manufactureDatePredicate = QUtils.contains(QGoods.goods.manufactureDate, params.get("manufactureDate"));

    //     return jpaQueryFactory.selectFrom(goods)
    //             .where(goodsNamePredicate, manufactureDatePredicate)
    //             .fetch();
    // }

    @Override
    public Long getBarcodeSeq(String productCode) {
        Long result = jpaQueryFactory.select(goods.barcode.max())
            .from(goods)
            .where(goods.productCode.eq(productCode))
            .fetchFirst();
        return result;
    }
}
