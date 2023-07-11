package com.example.hairbackend.domain.report.entity.embeddable;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QRecommendedStyles is a Querydsl query type for RecommendedStyles
 */
@Generated("com.querydsl.codegen.DefaultEmbeddableSerializer")
public class QRecommendedStyles extends BeanPath<RecommendedStyles> {

    private static final long serialVersionUID = -1628468990L;

    public static final QRecommendedStyles recommendedStyles = new QRecommendedStyles("recommendedStyles");

    public final StringPath bangWasEffectedBy = createString("bangWasEffectedBy");

    public final StringPath layeredWasEffectedBy = createString("layeredWasEffectedBy");

    public final StringPath lengthWasEffectedBy = createString("lengthWasEffectedBy");

    public final StringPath permWasEffectedBy = createString("permWasEffectedBy");

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> recommendedBang = createEnum("recommendedBang", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> recommendedLayered = createEnum("recommendedLayered", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> recommendedLength = createEnum("recommendedLength", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> recommendedPerm = createEnum("recommendedPerm", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public QRecommendedStyles(String variable) {
        super(RecommendedStyles.class, forVariable(variable));
    }

    public QRecommendedStyles(Path<? extends RecommendedStyles> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRecommendedStyles(PathMetadata metadata) {
        super(RecommendedStyles.class, metadata);
    }

}

