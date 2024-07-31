package com.account.accountbook.repository.etc.code;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.account.accountbook.entity.etc.code.Code;
import com.account.accountbook.entity.etc.code.QCode;
import com.account.accountbook.utils.QUtils;
import com.querydsl.core.types.Order;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQueryFactory;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
@Transactional
@SuppressWarnings("rawtypes")
public class CodeCustomRepositoryImpl implements CodeCustomRepository {
    
    private final JPAQueryFactory jpaQueryFactory;
    
    QCode code = QCode.code1;

    @Override
    public List<Code> findByParams(HashMap<String, String> params) {
        Predicate codeNamePredicate = QUtils.contains(code.codeName, params.get("codeName"));

        Predicate codePredicate = QUtils.eq(code.code, params.get("code"));
        
        Predicate upperCodePredicate = QUtils.eq(code.upperCode, params.get("upperCode"));

        List<OrderSpecifier> sort = new ArrayList<>();

        String sortType = params.get("sortType") == null ? "" : params.get("sortType");

        switch(sortType) {
            case "createDate": sort.add(new OrderSpecifier<>(Order.ASC, code.createDate)); break;
            default: sort.add(new OrderSpecifier<>(Order.ASC, code.sort)); break;
        }
        
        return jpaQueryFactory.selectFrom(code)
            .where(codeNamePredicate, codePredicate, upperCodePredicate, code.useYn.eq("Y"))
            .orderBy(sort.toArray(new OrderSpecifier[0]))
            .fetch();
    }  
    
    @Override
    public List<Code> getItemCodeList(String upperCodeParam, String codeParam) {        
        Predicate upperCodePredicate = QUtils.eq(code.upperCode, upperCodeParam);

        Predicate codePredicate = QUtils.eq(code.code, codeParam);

        return jpaQueryFactory.selectFrom(code)
            .where(codePredicate, upperCodePredicate)
            .orderBy(code.sort.asc())
            .fetch();
    }

    @Override
    public void deleteByUpperCodeAndCode(Code params) {
        Predicate codePredicate = QUtils.eq(code.code, params.getCode());

        Predicate upperCodePredicate = QUtils.eq(code.upperCode, params.getUpperCode());

        jpaQueryFactory.delete(code)
            .where(codePredicate, upperCodePredicate)
            .execute();
    }
}
