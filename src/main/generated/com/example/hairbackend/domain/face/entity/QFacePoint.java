package com.example.hairbackend.domain.face.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QFacePoint is a Querydsl query type for FacePoint
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFacePoint extends EntityPathBase<FacePoint> {

    private static final long serialVersionUID = 2084798300L;

    public static final QFacePoint facePoint = new QFacePoint("facePoint");

    public final com.example.hairbackend.domain.common.QBaseEntity _super = new com.example.hairbackend.domain.common.QBaseEntity(this);

    public final NumberPath<Integer> bottom_y = createNumber("bottom_y", Integer.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createdDate = _super.createdDate;

    public final NumberPath<Integer> eye_x = createNumber("eye_x", Integer.class);

    public final NumberPath<Integer> eye_y = createNumber("eye_y", Integer.class);

    public final NumberPath<Integer> face_left_x = createNumber("face_left_x", Integer.class);

    public final NumberPath<Integer> face_right_x = createNumber("face_right_x", Integer.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final NumberPath<Integer> lib_y = createNumber("lib_y", Integer.class);

    public final NumberPath<Integer> lower_y = createNumber("lower_y", Integer.class);

    public final NumberPath<Integer> middle_y = createNumber("middle_y", Integer.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> modifiedDate = _super.modifiedDate;

    public final NumberPath<Integer> upper_y = createNumber("upper_y", Integer.class);

    public QFacePoint(String variable) {
        super(FacePoint.class, forVariable(variable));
    }

    public QFacePoint(Path<? extends FacePoint> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFacePoint(PathMetadata metadata) {
        super(FacePoint.class, metadata);
    }

}

