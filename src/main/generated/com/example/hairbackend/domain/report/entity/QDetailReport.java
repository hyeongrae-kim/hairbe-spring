package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.example.hairbackend.domain.report.dto.DetailReport;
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

    public final ListPath<DescriptionOfSelectedEffect, QDescriptionOfSelectedEffect> bangDescription = this.<DescriptionOfSelectedEffect, QDescriptionOfSelectedEffect>createList("bangDescription", DescriptionOfSelectedEffect.class, QDescriptionOfSelectedEffect.class, PathInits.DIRECT2);

    public final com.example.hairbackend.domain.face.entity.QFaceAnalysis faceAnalysis;

    public final QFaceFeatureReport faceFeatureReport;

    public final QFacePhiltrumReport facePhiltrumReport;

    public final QFaceRatioReport faceRatioReport;

    public final QFaceShapeReport faceShapeReport;

    public final QFaceTempleReport faceTempleReport;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final ListPath<DescriptionOfSelectedEffect, QDescriptionOfSelectedEffect> layeredDescription = this.<DescriptionOfSelectedEffect, QDescriptionOfSelectedEffect>createList("layeredDescription", DescriptionOfSelectedEffect.class, QDescriptionOfSelectedEffect.class, PathInits.DIRECT2);

    public final ListPath<DescriptionOfSelectedEffect, QDescriptionOfSelectedEffect> lengthDescription = this.<DescriptionOfSelectedEffect, QDescriptionOfSelectedEffect>createList("lengthDescription", DescriptionOfSelectedEffect.class, QDescriptionOfSelectedEffect.class, PathInits.DIRECT2);

    public final ListPath<DescriptionOfSelectedEffect, QDescriptionOfSelectedEffect> permDescription = this.<DescriptionOfSelectedEffect, QDescriptionOfSelectedEffect>createList("permDescription", DescriptionOfSelectedEffect.class, QDescriptionOfSelectedEffect.class, PathInits.DIRECT2);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> recommendedBang = createEnum("recommendedBang", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> recommendedLayered = createEnum("recommendedLayered", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> recommendedLength = createEnum("recommendedLength", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> recommendedPerm = createEnum("recommendedPerm", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final ListPath<DescriptionOfSelectedEffect, QDescriptionOfSelectedEffect> secondWorstDescription = this.<DescriptionOfSelectedEffect, QDescriptionOfSelectedEffect>createList("secondWorstDescription", DescriptionOfSelectedEffect.class, QDescriptionOfSelectedEffect.class, PathInits.DIRECT2);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> secondWorstHairStyle = createEnum("secondWorstHairStyle", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final com.example.hairbackend.domain.user.entity.QUser user;

    public final ListPath<DescriptionOfSelectedEffect, QDescriptionOfSelectedEffect> worstDescription = this.<DescriptionOfSelectedEffect, QDescriptionOfSelectedEffect>createList("worstDescription", DescriptionOfSelectedEffect.class, QDescriptionOfSelectedEffect.class, PathInits.DIRECT2);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> worstHairStyle = createEnum("worstHairStyle", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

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
        this.facePhiltrumReport = inits.isInitialized("facePhiltrumReport") ? new QFacePhiltrumReport(forProperty("facePhiltrumReport")) : null;
        this.faceRatioReport = inits.isInitialized("faceRatioReport") ? new QFaceRatioReport(forProperty("faceRatioReport")) : null;
        this.faceShapeReport = inits.isInitialized("faceShapeReport") ? new QFaceShapeReport(forProperty("faceShapeReport")) : null;
        this.faceTempleReport = inits.isInitialized("faceTempleReport") ? new QFaceTempleReport(forProperty("faceTempleReport")) : null;
        this.user = inits.isInitialized("user") ? new com.example.hairbackend.domain.user.entity.QUser(forProperty("user")) : null;
    }

}

