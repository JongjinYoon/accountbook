package com.account.accountbook.repository;

import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.account.accountbook.entity.Code;
import com.account.accountbook.entity.QCode;
import com.account.accountbook.utils.QUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQueryFactory;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
@Transactional
public class CodeCustomRepositoryImpl implements CodeCustomRepository {
    
    private final JPAQueryFactory jpaQueryFactory;

    @Override
    public List<Code> findByParams(HashMap<String, String> params) {
        QCode code = QCode.code1;
        Predicate CodeNamePredicate = QUtils.contains(QCode.code1.codeName, params.get("codeName"));
        Predicate codePredicate = QUtils.eq(QCode.code1.code, params.get("code"));
        Predicate upperCodePredicate = QUtils.eq(QCode.code1.upperCode, params.get("upperCode"));

        return jpaQueryFactory.selectFrom(code)
            .where(CodeNamePredicate, codePredicate, upperCodePredicate)
            .fetch();
    }
}
