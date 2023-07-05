package com.example.hairbackend.domain.hair.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QStyleWeight is a Querydsl query type for StyleWeight
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QStyleWeight extends EntityPathBase<StyleWeight> {

    private static final long serialVersionUID = -1872760371L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QStyleWeight styleWeight = new QStyleWeight("styleWeight");

    public final StringPath description = createString("description");

    public final QFeatureWeight featureWeight;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.SentimentType> sentimentType = createEnum("sentimentType", com.example.hairbackend.domain.hair.entity.Enum.SentimentType.class);

    public final StringPath title = createString("title");

    public QStyleWeight(String variable) {
        this(StyleWeight.class, forVariable(variable), INITS);
    }

    public QStyleWeight(Path<? extends StyleWeight> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QStyleWeight(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QStyleWeight(PathMetadata metadata, PathInits inits) {
        this(StyleWeight.class, metadata, inits);
    }

    public QStyleWeight(Class<? extends StyleWeight> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.featureWeight = inits.isInitialized("featureWeight") ? new QFeatureWeight(forProperty("featureWeight")) : null;
    }

}

