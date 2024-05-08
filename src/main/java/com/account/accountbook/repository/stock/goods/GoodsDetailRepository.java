package com.account.accountbook.repository.stock.goods;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.account.accountbook.entity.stock.goods.GoodsDetail;

public interface GoodsDetailRepository extends JpaRepository<GoodsDetail, Integer>, GoodsDetailCustomRepository {
    List<GoodsDetail> findByGoodsCodeAndDeleteYn(String goodsCode, String deleteYn);

    List<GoodsDetail> findByGoodsCode(String goodsCode);

    void deleteByGoodsCode(String goodsCode);
}
