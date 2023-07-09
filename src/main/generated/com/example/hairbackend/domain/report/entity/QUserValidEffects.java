package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUserValidEffects is a Querydsl query type for UserValidEffects
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUserValidEffects extends EntityPathBase<UserValidEffects> {

    private static final long serialVersionUID = -672537313L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUserValidEffects userValidEffects = new QUserValidEffects("userValidEffects");

    public final com.example.hairbackend.domain.common.QBaseEntity _super = new com.example.hairbackend.domain.common.QBaseEntity(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createdDate = _super.createdDate;

    public final QEffectOfStyle effectOfStyle;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> modifiedDate = _super.modifiedDate;

    public final NumberPath<Float> score = createNumber("score", Float.class);

    public final QUserFaceAnalysisResults userFaceAnalysisResults;

    public QUserValidEffects(String variable) {
        this(UserValidEffects.class, forVariable(variable), INITS);
    }

    public QUserValidEffects(Path<? extends UserValidEffects> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUserValidEffects(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUserValidEffects(PathMetadata metadata, PathInits inits) {
        this(UserValidEffects.class, metadata, inits);
    }

    public QUserValidEffects(Class<? extends UserValidEffects> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.effectOfStyle = inits.isInitialized("effectOfStyle") ? new QEffectOfStyle(forProperty("effectOfStyle")) : null;
        this.userFaceAnalysisResults = inits.isInitialized("userFaceAnalysisResults") ? new QUserFaceAnalysisResults(forProperty("userFaceAnalysisResults"), inits.get("userFaceAnalysisResults")) : null;
    }

}

