package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QFaceTempleReport is a Querydsl query type for FaceTempleReport
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFaceTempleReport extends EntityPathBase<FaceTempleReport> {

    private static final long serialVersionUID = 1854699308L;

    public static final QFaceTempleReport faceTempleReport = new QFaceTempleReport("faceTempleReport");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public QFaceTempleReport(String variable) {
        super(FaceTempleReport.class, forVariable(variable));
    }

    public QFaceTempleReport(Path<? extends FaceTempleReport> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFaceTempleReport(PathMetadata metadata) {
        super(FaceTempleReport.class, metadata);
    }

}

