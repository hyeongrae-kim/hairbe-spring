package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QDescriptionOfEffect is a Querydsl query type for DescriptionOfEffect
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QDescriptionOfEffect extends EntityPathBase<DescriptionOfEffect> {

    private static final long serialVersionUID = 553985878L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QDescriptionOfEffect descriptionOfEffect = new QDescriptionOfEffect("descriptionOfEffect");

    public final QEffectOfStyle effectOfStyle;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final BooleanPath isRecommended = createBoolean("isRecommended");

    public final StringPath message = createString("message");

    public final StringPath subMessage = createString("subMessage");

    public QDescriptionOfEffect(String variable) {
        this(DescriptionOfEffect.class, forVariable(variable), INITS);
    }

    public QDescriptionOfEffect(Path<? extends DescriptionOfEffect> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QDescriptionOfEffect(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QDescriptionOfEffect(PathMetadata metadata, PathInits inits) {
        this(DescriptionOfEffect.class, metadata, inits);
    }

    public QDescriptionOfEffect(Class<? extends DescriptionOfEffect> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.effectOfStyle = inits.isInitialized("effectOfStyle") ? new QEffectOfStyle(forProperty("effectOfStyle")) : null;
    }

}

