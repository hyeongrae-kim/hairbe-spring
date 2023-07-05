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

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.Bang> bangType = createEnum("bangType", com.example.hairbackend.domain.hair.entity.Enum.Bang.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.Cut> cutType = createEnum("cutType", com.example.hairbackend.domain.hair.entity.Enum.Cut.class);

    public final StringPath description = createString("description");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath img_url = createString("img_url");

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairLength> lengthType = createEnum("lengthType", com.example.hairbackend.domain.hair.entity.Enum.HairLength.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.Perm> permType = createEnum("permType", com.example.hairbackend.domain.hair.entity.Enum.Perm.class);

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

