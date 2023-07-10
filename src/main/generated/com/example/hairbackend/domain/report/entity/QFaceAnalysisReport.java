package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QFaceAnalysisReport is a Querydsl query type for FaceAnalysisReport
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFaceAnalysisReport extends EntityPathBase<FaceAnalysisReport> {

    private static final long serialVersionUID = 1981149115L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QFaceAnalysisReport faceAnalysisReport = new QFaceAnalysisReport("faceAnalysisReport");

    public final com.example.hairbackend.domain.common.QBaseEntity _super = new com.example.hairbackend.domain.common.QBaseEntity(this);

    public final StringPath bangWasEffectedBy = createString("bangWasEffectedBy");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createdDate = _super.createdDate;

    public final QFaceFeatureReport faceFeatureReport;

    public final QFacePhiltrumReport facePhiltrumReport;

    public final QFaceRatioReport faceRatioReport;

    public final QFaceShapeReport faceShapeReport;

    public final QFaceTempleReport faceTempleReport;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath layeredWasEffectedBy = createString("layeredWasEffectedBy");

    public final StringPath lengthWasEffectedBy = createString("lengthWasEffectedBy");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> modifiedDate = _super.modifiedDate;

    public final StringPath permWasEffectedBy = createString("permWasEffectedBy");

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> RecommendedBang = createEnum("RecommendedBang", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> RecommendedLayered = createEnum("RecommendedLayered", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> RecommendedLength = createEnum("RecommendedLength", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> RecommendedPerm = createEnum("RecommendedPerm", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> secondWorstStyle = createEnum("secondWorstStyle", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final StringPath secondWorstWasEffectedBy = createString("secondWorstWasEffectedBy");

    public final com.example.hairbackend.domain.user.entity.QUser user;

    public final ListPath<ValidDescriptionOfEffect, QValidDescriptionOfEffect> ValidDescriptionOfEffects = this.<ValidDescriptionOfEffect, QValidDescriptionOfEffect>createList("ValidDescriptionOfEffects", ValidDescriptionOfEffect.class, QValidDescriptionOfEffect.class, PathInits.DIRECT2);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> worstStyle = createEnum("worstStyle", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final StringPath worstWasEffectedBy = createString("worstWasEffectedBy");

    public QFaceAnalysisReport(String variable) {
        this(FaceAnalysisReport.class, forVariable(variable), INITS);
    }

    public QFaceAnalysisReport(Path<? extends FaceAnalysisReport> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QFaceAnalysisReport(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QFaceAnalysisReport(PathMetadata metadata, PathInits inits) {
        this(FaceAnalysisReport.class, metadata, inits);
    }

    public QFaceAnalysisReport(Class<? extends FaceAnalysisReport> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.faceFeatureReport = inits.isInitialized("faceFeatureReport") ? new QFaceFeatureReport(forProperty("faceFeatureReport")) : null;
        this.facePhiltrumReport = inits.isInitialized("facePhiltrumReport") ? new QFacePhiltrumReport(forProperty("facePhiltrumReport")) : null;
        this.faceRatioReport = inits.isInitialized("faceRatioReport") ? new QFaceRatioReport(forProperty("faceRatioReport")) : null;
        this.faceShapeReport = inits.isInitialized("faceShapeReport") ? new QFaceShapeReport(forProperty("faceShapeReport")) : null;
        this.faceTempleReport = inits.isInitialized("faceTempleReport") ? new QFaceTempleReport(forProperty("faceTempleReport")) : null;
        this.user = inits.isInitialized("user") ? new com.example.hairbackend.domain.user.entity.QUser(forProperty("user")) : null;
    }

}

