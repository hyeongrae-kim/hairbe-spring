package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QFaceShapeReport is a Querydsl query type for FaceShapeReport
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFaceShapeReport extends EntityPathBase<FaceShapeReport> {

    private static final long serialVersionUID = 977880970L;

    public static final QFaceShapeReport faceShapeReport = new QFaceShapeReport("faceShapeReport");

    public final StringPath description = createString("description");

    public final EnumPath<com.example.hairbackend.domain.face.entity.Enum.FaceLengthType> faceLengthType = createEnum("faceLengthType", com.example.hairbackend.domain.face.entity.Enum.FaceLengthType.class);

    public final EnumPath<com.example.hairbackend.domain.face.entity.Enum.FaceShapeType> faceShapeType = createEnum("faceShapeType", com.example.hairbackend.domain.face.entity.Enum.FaceShapeType.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath imgUrl = createString("imgUrl");

    public final StringPath name = createString("name");

    public final StringPath prefix = createString("prefix");

    public QFaceShapeReport(String variable) {
        super(FaceShapeReport.class, forVariable(variable));
    }

    public QFaceShapeReport(Path<? extends FaceShapeReport> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFaceShapeReport(PathMetadata metadata) {
        super(FaceShapeReport.class, metadata);
    }

}

