package com.account.accountbook.entity.primaryKey;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class GoodsDetailPK implements Serializable {
    private String ownerCode;
    private String goodsDetailCode;
    private String goodsCode;
}
