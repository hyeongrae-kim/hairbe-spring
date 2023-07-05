package com.example.hairbackend.domain.face.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QFaceImage is a Querydsl query type for FaceImage
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFaceImage extends EntityPathBase<FaceImage> {

    private static final long serialVersionUID = 2078266151L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QFaceImage faceImage = new QFaceImage("faceImage");

    public final com.example.hairbackend.domain.common.QBaseEntity _super = new com.example.hairbackend.domain.common.QBaseEntity(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createdDate = _super.createdDate;

    public final StringPath cropFilePath = createString("cropFilePath");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> modifiedDate = _super.modifiedDate;

    public final StringPath originalFilename = createString("originalFilename");

    public final StringPath originalFilePath = createString("originalFilePath");

    public final StringPath serverFilename = createString("serverFilename");

    public final com.example.hairbackend.domain.user.entity.QUser user;

    public QFaceImage(String variable) {
        this(FaceImage.class, forVariable(variable), INITS);
    }

    public QFaceImage(Path<? extends FaceImage> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QFaceImage(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QFaceImage(PathMetadata metadata, PathInits inits) {
        this(FaceImage.class, metadata, inits);
    }

    public QFaceImage(Class<? extends FaceImage> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.user = inits.isInitialized("user") ? new com.example.hairbackend.domain.user.entity.QUser(forProperty("user")) : null;
    }

}

