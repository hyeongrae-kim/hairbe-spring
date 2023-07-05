package com.example.hairbackend.domain.face.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QFaceRatio is a Querydsl query type for FaceRatio
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFaceRatio extends EntityPathBase<FaceRatio> {

    private static final long serialVersionUID = 2086238679L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QFaceRatio faceRatio = new QFaceRatio("faceRatio");

    public final com.example.hairbackend.domain.common.QBaseEntity _super = new com.example.hairbackend.domain.common.QBaseEntity(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createdDate = _super.createdDate;

    public final NumberPath<Float> eyesRatio = createNumber("eyesRatio", Float.class);

    public final NumberPath<Float> faceHeight = createNumber("faceHeight", Float.class);

    public final QFaceImage faceImage;

    public final NumberPath<Float> faceWidth = createNumber("faceWidth", Float.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final NumberPath<Float> lowerFace = createNumber("lowerFace", Float.class);

    public final NumberPath<Float> midFace = createNumber("midFace", Float.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> modifiedDate = _super.modifiedDate;

    public final NumberPath<Float> philtrumRatio = createNumber("philtrumRatio", Float.class);

    public final NumberPath<Float> templeRatio = createNumber("templeRatio", Float.class);

    public final NumberPath<Float> upperFace = createNumber("upperFace", Float.class);

    public final com.example.hairbackend.domain.user.entity.QUser user;

    public QFaceRatio(String variable) {
        this(FaceRatio.class, forVariable(variable), INITS);
    }

    public QFaceRatio(Path<? extends FaceRatio> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QFaceRatio(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QFaceRatio(PathMetadata metadata, PathInits inits) {
        this(FaceRatio.class, metadata, inits);
    }

    public QFaceRatio(Class<? extends FaceRatio> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.faceImage = inits.isInitialized("faceImage") ? new QFaceImage(forProperty("faceImage"), inits.get("faceImage")) : null;
        this.user = inits.isInitialized("user") ? new com.example.hairbackend.domain.user.entity.QUser(forProperty("user")) : null;
    }

}

