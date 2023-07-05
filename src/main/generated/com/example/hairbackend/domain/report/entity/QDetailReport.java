package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QDetailReport is a Querydsl query type for DetailReport
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QDetailReport extends EntityPathBase<DetailReport> {

    private static final long serialVersionUID = -488202189L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QDetailReport detailReport = new QDetailReport("detailReport");

    public final com.example.hairbackend.domain.face.entity.QFaceAnalysis faceAnalysis;

    public final QFaceFeatureReport faceFeatureReport;

    public final QFaceRatioReport faceRatioReport;

    public final QFaceShapeReport faceShapeReport;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final com.example.hairbackend.domain.user.entity.QUser user;

    public QDetailReport(String variable) {
        this(DetailReport.class, forVariable(variable), INITS);
    }

    public QDetailReport(Path<? extends DetailReport> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QDetailReport(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QDetailReport(PathMetadata metadata, PathInits inits) {
        this(DetailReport.class, metadata, inits);
    }

    public QDetailReport(Class<? extends DetailReport> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.faceAnalysis = inits.isInitialized("faceAnalysis") ? new com.example.hairbackend.domain.face.entity.QFaceAnalysis(forProperty("faceAnalysis"), inits.get("faceAnalysis")) : null;
        this.faceFeatureReport = inits.isInitialized("faceFeatureReport") ? new QFaceFeatureReport(forProperty("faceFeatureReport")) : null;
        this.faceRatioReport = inits.isInitialized("faceRatioReport") ? new QFaceRatioReport(forProperty("faceRatioReport")) : null;
        this.faceShapeReport = inits.isInitialized("faceShapeReport") ? new QFaceShapeReport(forProperty("faceShapeReport")) : null;
        this.user = inits.isInitialized("user") ? new com.example.hairbackend.domain.user.entity.QUser(forProperty("user")) : null;
    }

}

