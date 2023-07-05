package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QPartReport is a Querydsl query type for PartReport
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPartReport extends EntityPathBase<PartReport> {

    private static final long serialVersionUID = 1320396245L;

    public static final QPartReport partReport = new QPartReport("partReport");

    public final StringPath description = createString("description");

    public final EnumPath<com.example.hairbackend.domain.face.entity.FaceRatioType> faceRatioType = createEnum("faceRatioType", com.example.hairbackend.domain.face.entity.FaceRatioType.class);

    public final EnumPath<com.example.hairbackend.domain.face.entity.FaceShapeType> faceShapeType = createEnum("faceShapeType", com.example.hairbackend.domain.face.entity.FaceShapeType.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath imgUrl = createString("imgUrl");

    public final EnumPath<Part> part = createEnum("part", Part.class);

    public final StringPath title = createString("title");

    public QPartReport(String variable) {
        super(PartReport.class, forVariable(variable));
    }

    public QPartReport(Path<? extends PartReport> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPartReport(PathMetadata metadata) {
        super(PartReport.class, metadata);
    }

}

