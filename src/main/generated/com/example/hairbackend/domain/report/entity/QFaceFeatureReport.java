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

    public final com.example.hairbackend.domain.common.QBaseEntity _super = new com.example.hairbackend.domain.common.QBaseEntity(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createdDate = _super.createdDate;

    public final StringPath description = createString("description");

    public final EnumPath<com.example.hairbackend.domain.face.entity.Enum.FaceFeatureType> faceFeatureType = createEnum("faceFeatureType", com.example.hairbackend.domain.face.entity.Enum.FaceFeatureType.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath imgUrl = createString("imgUrl");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> modifiedDate = _super.modifiedDate;

    public final StringPath title = createString("title");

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

