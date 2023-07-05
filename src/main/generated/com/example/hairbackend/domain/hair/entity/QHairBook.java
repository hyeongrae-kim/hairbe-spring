package com.example.hairbackend.domain.hair.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QHairBook is a Querydsl query type for HairBook
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QHairBook extends EntityPathBase<HairBook> {

    private static final long serialVersionUID = -849574361L;

    public static final QHairBook hairBook = new QHairBook("hairBook");

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> bangType = createEnum("bangType", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final StringPath description = createString("description");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath img_url = createString("img_url");

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> layeredType = createEnum("layeredType", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> lengthType = createEnum("lengthType", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> permType = createEnum("permType", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final StringPath title = createString("title");

    public QHairBook(String variable) {
        super(HairBook.class, forVariable(variable));
    }

    public QHairBook(Path<? extends HairBook> path) {
        super(path.getType(), path.getMetadata());
    }

    public QHairBook(PathMetadata metadata) {
        super(HairBook.class, metadata);
    }

}

