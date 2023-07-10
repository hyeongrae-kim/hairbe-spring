package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QValidDescriptionOfEffect is a Querydsl query type for ValidDescriptionOfEffect
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QValidDescriptionOfEffect extends EntityPathBase<ValidDescriptionOfEffect> {

    private static final long serialVersionUID = -185089258L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QValidDescriptionOfEffect validDescriptionOfEffect = new QValidDescriptionOfEffect("validDescriptionOfEffect");

    public final com.example.hairbackend.domain.common.QBaseEntity _super = new com.example.hairbackend.domain.common.QBaseEntity(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createdDate = _super.createdDate;

    public final QDescriptionOfEffect descriptionOfEffect;

    public final QFaceAnalysisReport faceAnalysisReport;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> modifiedDate = _super.modifiedDate;

    public QValidDescriptionOfEffect(String variable) {
        this(ValidDescriptionOfEffect.class, forVariable(variable), INITS);
    }

    public QValidDescriptionOfEffect(Path<? extends ValidDescriptionOfEffect> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QValidDescriptionOfEffect(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QValidDescriptionOfEffect(PathMetadata metadata, PathInits inits) {
        this(ValidDescriptionOfEffect.class, metadata, inits);
    }

    public QValidDescriptionOfEffect(Class<? extends ValidDescriptionOfEffect> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.descriptionOfEffect = inits.isInitialized("descriptionOfEffect") ? new QDescriptionOfEffect(forProperty("descriptionOfEffect"), inits.get("descriptionOfEffect")) : null;
        this.faceAnalysisReport = inits.isInitialized("faceAnalysisReport") ? new QFaceAnalysisReport(forProperty("faceAnalysisReport"), inits.get("faceAnalysisReport")) : null;
    }

}

