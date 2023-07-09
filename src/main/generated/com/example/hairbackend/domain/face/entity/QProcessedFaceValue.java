package com.example.hairbackend.domain.face.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QProcessedFaceValue is a Querydsl query type for ProcessedFaceValue
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QProcessedFaceValue extends EntityPathBase<ProcessedFaceValue> {

    private static final long serialVersionUID = -610580131L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QProcessedFaceValue processedFaceValue = new QProcessedFaceValue("processedFaceValue");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final com.example.hairbackend.domain.user.entity.QUser user;

    public QProcessedFaceValue(String variable) {
        this(ProcessedFaceValue.class, forVariable(variable), INITS);
    }

    public QProcessedFaceValue(Path<? extends ProcessedFaceValue> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QProcessedFaceValue(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QProcessedFaceValue(PathMetadata metadata, PathInits inits) {
        this(ProcessedFaceValue.class, metadata, inits);
    }

    public QProcessedFaceValue(Class<? extends ProcessedFaceValue> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.user = inits.isInitialized("user") ? new com.example.hairbackend.domain.user.entity.QUser(forProperty("user")) : null;
    }

}

