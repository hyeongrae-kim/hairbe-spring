package com.example.hairbackend.domain.hair.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QFeatureWeight is a Querydsl query type for FeatureWeight
 */
@Generated("com.querydsl.codegen.DefaultEmbeddableSerializer")
public class QFeatureWeight extends BeanPath<FeatureWeight> {

    private static final long serialVersionUID = 791217746L;

    public static final QFeatureWeight featureWeight = new QFeatureWeight("featureWeight");

    public QFeatureWeight(String variable) {
        super(FeatureWeight.class, forVariable(variable));
    }

    public QFeatureWeight(Path<? extends FeatureWeight> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFeatureWeight(PathMetadata metadata) {
        super(FeatureWeight.class, metadata);
    }

}

