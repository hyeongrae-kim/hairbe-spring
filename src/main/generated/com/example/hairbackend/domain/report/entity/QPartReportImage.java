package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QPartReportImage is a Querydsl query type for PartReportImage
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPartReportImage extends EntityPathBase<PartReportImage> {

    private static final long serialVersionUID = -394563450L;

    public static final QPartReportImage partReportImage = new QPartReportImage("partReportImage");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath imgUrl = createString("imgUrl");

    public QPartReportImage(String variable) {
        super(PartReportImage.class, forVariable(variable));
    }

    public QPartReportImage(Path<? extends PartReportImage> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPartReportImage(PathMetadata metadata) {
        super(PartReportImage.class, metadata);
    }

}

