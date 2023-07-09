package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUserFaceAnalysisResults is a Querydsl query type for UserFaceAnalysisResults
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUserFaceAnalysisResults extends EntityPathBase<UserFaceAnalysisResults> {

    private static final long serialVersionUID = 2143363972L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUserFaceAnalysisResults userFaceAnalysisResults = new QUserFaceAnalysisResults("userFaceAnalysisResults");

    public final com.example.hairbackend.domain.common.QBaseEntity _super = new com.example.hairbackend.domain.common.QBaseEntity(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createdDate = _super.createdDate;

    public final QFaceFeatureReport faceFeatureReport;

    public final QFacePhiltrumReport facePhiltrumReport;

    public final QFaceRatioReport faceRatioReport;

    public final QFaceShapeReport faceShapeReport;

    public final QFaceTempleReport faceTempleReport;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> modifiedDate = _super.modifiedDate;

    public final com.example.hairbackend.domain.user.entity.QUser user;

    public QUserFaceAnalysisResults(String variable) {
        this(UserFaceAnalysisResults.class, forVariable(variable), INITS);
    }

    public QUserFaceAnalysisResults(Path<? extends UserFaceAnalysisResults> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUserFaceAnalysisResults(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUserFaceAnalysisResults(PathMetadata metadata, PathInits inits) {
        this(UserFaceAnalysisResults.class, metadata, inits);
    }

    public QUserFaceAnalysisResults(Class<? extends UserFaceAnalysisResults> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.faceFeatureReport = inits.isInitialized("faceFeatureReport") ? new QFaceFeatureReport(forProperty("faceFeatureReport")) : null;
        this.facePhiltrumReport = inits.isInitialized("facePhiltrumReport") ? new QFacePhiltrumReport(forProperty("facePhiltrumReport")) : null;
        this.faceRatioReport = inits.isInitialized("faceRatioReport") ? new QFaceRatioReport(forProperty("faceRatioReport")) : null;
        this.faceShapeReport = inits.isInitialized("faceShapeReport") ? new QFaceShapeReport(forProperty("faceShapeReport")) : null;
        this.faceTempleReport = inits.isInitialized("faceTempleReport") ? new QFaceTempleReport(forProperty("faceTempleReport")) : null;
        this.user = inits.isInitialized("user") ? new com.example.hairbackend.domain.user.entity.QUser(forProperty("user")) : null;
    }

}

