package com.example.hairbackend.domain.face.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QFaceAnalysis is a Querydsl query type for FaceAnalysis
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFaceAnalysis extends EntityPathBase<FaceAnalysis> {

    private static final long serialVersionUID = 1508582800L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QFaceAnalysis faceAnalysis = new QFaceAnalysis("faceAnalysis");

    public final com.example.hairbackend.domain.report.entity.QDetailReport detailReport;

    public final QFaceFeature faceFeature;

    public final QFaceImage faceImage;

    public final QFacePoint facePoint;

    public final QFaceRatio faceRatio;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final com.example.hairbackend.domain.user.entity.QUser user;

    public QFaceAnalysis(String variable) {
        this(FaceAnalysis.class, forVariable(variable), INITS);
    }

    public QFaceAnalysis(Path<? extends FaceAnalysis> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QFaceAnalysis(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QFaceAnalysis(PathMetadata metadata, PathInits inits) {
        this(FaceAnalysis.class, metadata, inits);
    }

    public QFaceAnalysis(Class<? extends FaceAnalysis> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.detailReport = inits.isInitialized("detailReport") ? new com.example.hairbackend.domain.report.entity.QDetailReport(forProperty("detailReport"), inits.get("detailReport")) : null;
        this.faceFeature = inits.isInitialized("faceFeature") ? new QFaceFeature(forProperty("faceFeature"), inits.get("faceFeature")) : null;
        this.faceImage = inits.isInitialized("faceImage") ? new QFaceImage(forProperty("faceImage"), inits.get("faceImage")) : null;
        this.facePoint = inits.isInitialized("facePoint") ? new QFacePoint(forProperty("facePoint")) : null;
        this.faceRatio = inits.isInitialized("faceRatio") ? new QFaceRatio(forProperty("faceRatio"), inits.get("faceRatio")) : null;
        this.user = inits.isInitialized("user") ? new com.example.hairbackend.domain.user.entity.QUser(forProperty("user")) : null;
    }

}

