package com.account.accountbook.repository.stock.goods;

import java.util.HashMap;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.account.accountbook.dto.stock.goods.GoodsDetailListDto;
import com.account.accountbook.dto.stock.goods.GoodsListDto;
import com.account.accountbook.entity.common.QCode;
import com.account.accountbook.entity.goods.QGoods;
import com.account.accountbook.entity.stock.goods.QGoodsDetail;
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
public class GoodsDetailCustomRepositoryImpl implements GoodsDetailCustomRepository {
    
    private final JPAQueryFactory jpaQueryFactory;
    QGoodsDetail goodsDetail = QGoodsDetail.goodsDetail;
    QCode code = QCode.code1;

    @Override
    public List<GoodsDetailListDto> getGoodsDetailList(String productCode, String subCompanyCode, String goodsCode) {
        Predicate productCodePredicate = QUtils.contains(goodsDetail.productCode, productCode);
        Predicate subConpanyCodePredicate = QUtils.contains(goodsDetail.subCompanyCode, subCompanyCode);
        Predicate goodsCodePredicate = QUtils.contains(goodsDetail.goodsCode, goodsCode);

        List<GoodsDetailListDto> result = jpaQueryFactory
            .select(Projections
                    .fields(GoodsDetailListDto.class,
                            goodsDetail.size,
                            goodsDetail.texture,
                            goodsDetail.detailCnt,
                            goodsDetail.eachPrice,
                            goodsDetail.configCnt,
                            ExpressionUtils
                            .as(JPAExpressions
                                .select(code.codeName)
                                .from(code)
                                .where(code.code.eq(goodsDetail.subCompanyCode)),"subCompanyCode"),
                            goodsDetail.spec
                    ))
            .from(goodsDetail)
            .where(productCodePredicate, subConpanyCodePredicate, goodsCodePredicate, goodsDetail.useYn.eq("Y"), goodsDetail.deleteYn.eq("N"))
            .fetch();

        return result;
    }
}
