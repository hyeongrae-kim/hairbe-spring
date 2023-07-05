package com.example.hairbackend.infrastructure.hair.repository;

import com.example.hairbackend.domain.hair.entity.Enum.Bang;
import com.example.hairbackend.domain.hair.entity.Enum.Cut;
import com.example.hairbackend.domain.hair.entity.Enum.HairLength;
import com.example.hairbackend.domain.hair.entity.Enum.Perm;
import com.example.hairbackend.domain.hair.entity.HairBook;
import com.example.hairbackend.domain.hair.entity.QHairBook;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class QueryDslHairBookRepository {
    private final EntityManager em;
    public List<HairBook> findByTags(HairLength hairLength, Bang bang, Cut cut, Perm perm) {
        JPAQueryFactory queryFactory = new JPAQueryFactory(em);
        QHairBook hairBook = QHairBook.hairBook;

        BooleanBuilder builder = new BooleanBuilder();
        if (!Objects.isNull(hairLength)) {
            builder.and(hairBook.lengthType.eq(hairLength));
        }
        if (!Objects.isNull(bang)) {
            builder.and(hairBook.bangType.eq(bang));
        }
        if (!Objects.isNull(cut)) {
            builder.and(hairBook.cutType.eq(cut));
        }
        if (!Objects.isNull(perm)) {
            builder.and(hairBook.permType.eq(perm));
        }

        return queryFactory
                .selectFrom(hairBook)
                .where(builder)
                .fetch();
    }


}
