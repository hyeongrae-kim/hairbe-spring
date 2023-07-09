package com.example.hairbackend.domain.face.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QFaceFeature is a Querydsl query type for FaceFeature
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFaceFeature extends EntityPathBase<FaceFeature> {

    private static final long serialVersionUID = 1457807810L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QFaceFeature faceFeature = new QFaceFeature("faceFeature");

    public final com.example.hairbackend.domain.common.QBaseEntity _super = new com.example.hairbackend.domain.common.QBaseEntity(this);

    public final BooleanPath cheekbone = createBoolean("cheekbone");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createdDate = _super.createdDate;

    public final StringPath eyesType = createString("eyesType");

    public final StringPath faceHeightPart = createString("faceHeightPart");

    public final StringPath faceHeightType = createString("faceHeightType");

    public final EnumPath<com.example.hairbackend.domain.face.entity.Enum.FaceLengthType> faceLengthType = createEnum("faceLengthType", com.example.hairbackend.domain.face.entity.Enum.FaceLengthType.class);

    public final EnumPath<com.example.hairbackend.domain.face.entity.Enum.FaceShapeType> faceShapeType = createEnum("faceShapeType", com.example.hairbackend.domain.face.entity.Enum.FaceShapeType.class);

    public final StringPath faceType = createString("faceType");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final EnumPath<com.example.hairbackend.domain.face.entity.Enum.JawShapeType> jawShape = createEnum("jawShape", com.example.hairbackend.domain.face.entity.Enum.JawShapeType.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> modifiedDate = _super.modifiedDate;

    public final StringPath philtrumType = createString("philtrumType");

    public final StringPath templeType = createString("templeType");

    public final com.example.hairbackend.domain.user.entity.QUser user;

    public QFaceFeature(String variable) {
        this(FaceFeature.class, forVariable(variable), INITS);
    }

    public QFaceFeature(Path<? extends FaceFeature> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QFaceFeature(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QFaceFeature(PathMetadata metadata, PathInits inits) {
        this(FaceFeature.class, metadata, inits);
    }

    public QFaceFeature(Class<? extends FaceFeature> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.user = inits.isInitialized("user") ? new com.example.hairbackend.domain.user.entity.QUser(forProperty("user")) : null;
    }

}

