package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QDescriptionOfEachEffect is a Querydsl query type for DescriptionOfEachEffect
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QDescriptionOfEachEffect extends EntityPathBase<DescriptionOfEachEffect> {

    private static final long serialVersionUID = -1899510217L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QDescriptionOfEachEffect descriptionOfEachEffect = new QDescriptionOfEachEffect("descriptionOfEachEffect");

    public final QEffectOfStyle effectOfStyle;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final BooleanPath isRecommended = createBoolean("isRecommended");

    public final StringPath message = createString("message");

    public final StringPath subMessage = createString("subMessage");

    public QDescriptionOfEachEffect(String variable) {
        this(DescriptionOfEachEffect.class, forVariable(variable), INITS);
    }

    public QDescriptionOfEachEffect(Path<? extends DescriptionOfEachEffect> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QDescriptionOfEachEffect(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QDescriptionOfEachEffect(PathMetadata metadata, PathInits inits) {
        this(DescriptionOfEachEffect.class, metadata, inits);
    }

    public QDescriptionOfEachEffect(Class<? extends DescriptionOfEachEffect> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.effectOfStyle = inits.isInitialized("effectOfStyle") ? new QEffectOfStyle(forProperty("effectOfStyle")) : null;
    }

}

