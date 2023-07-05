package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QFaceFeatureReport is a Querydsl query type for FaceFeatureReport
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFaceFeatureReport extends EntityPathBase<FaceFeatureReport> {

    private static final long serialVersionUID = 1999396319L;

    public static final QFaceFeatureReport faceFeatureReport = new QFaceFeatureReport("faceFeatureReport");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public QFaceFeatureReport(String variable) {
        super(FaceFeatureReport.class, forVariable(variable));
    }

    public QFaceFeatureReport(Path<? extends FaceFeatureReport> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFaceFeatureReport(PathMetadata metadata) {
        super(FaceFeatureReport.class, metadata);
    }

}

