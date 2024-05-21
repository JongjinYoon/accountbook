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
public class CodePK implements Serializable {
    private String ownerCode;
    private String code;
    private String upperCode;
}
