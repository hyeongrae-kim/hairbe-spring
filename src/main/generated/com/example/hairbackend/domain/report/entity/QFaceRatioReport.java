package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QFaceRatioReport is a Querydsl query type for FaceRatioReport
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFaceRatioReport extends EntityPathBase<FaceRatioReport> {

    private static final long serialVersionUID = 843894900L;

    public static final QFaceRatioReport faceRatioReport = new QFaceRatioReport("faceRatioReport");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public QFaceRatioReport(String variable) {
        super(FaceRatioReport.class, forVariable(variable));
    }

    public QFaceRatioReport(Path<? extends FaceRatioReport> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFaceRatioReport(PathMetadata metadata) {
        super(FaceRatioReport.class, metadata);
    }

}

