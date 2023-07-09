package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QFacePhiltrumReport is a Querydsl query type for FacePhiltrumReport
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFacePhiltrumReport extends EntityPathBase<FacePhiltrumReport> {

    private static final long serialVersionUID = -1610295728L;

    public static final QFacePhiltrumReport facePhiltrumReport = new QFacePhiltrumReport("facePhiltrumReport");

    public final StringPath description = createString("description");

    public final EnumPath<com.example.hairbackend.domain.face.entity.Enum.FacePhiltrumType> facePhiltrumType = createEnum("facePhiltrumType", com.example.hairbackend.domain.face.entity.Enum.FacePhiltrumType.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath imgUrl = createString("imgUrl");

    public final StringPath title = createString("title");

    public QFacePhiltrumReport(String variable) {
        super(FacePhiltrumReport.class, forVariable(variable));
    }

    public QFacePhiltrumReport(Path<? extends FacePhiltrumReport> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFacePhiltrumReport(PathMetadata metadata) {
        super(FacePhiltrumReport.class, metadata);
    }

}

