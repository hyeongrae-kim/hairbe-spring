package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QDescriptionOfSelectedEffect is a Querydsl query type for DescriptionOfSelectedEffect
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QDescriptionOfSelectedEffect extends EntityPathBase<DescriptionOfSelectedEffect> {

    private static final long serialVersionUID = 1124389073L;

    public static final QDescriptionOfSelectedEffect descriptionOfSelectedEffect = new QDescriptionOfSelectedEffect("descriptionOfSelectedEffect");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final BooleanPath isBest = createBoolean("isBest");

    public final BooleanPath isOverOne = createBoolean("isOverOne");

    public final StringPath message = createString("message");

    public final StringPath subMessage = createString("subMessage");

    public QDescriptionOfSelectedEffect(String variable) {
        super(DescriptionOfSelectedEffect.class, forVariable(variable));
    }

    public QDescriptionOfSelectedEffect(Path<? extends DescriptionOfSelectedEffect> path) {
        super(path.getType(), path.getMetadata());
    }

    public QDescriptionOfSelectedEffect(PathMetadata metadata) {
        super(DescriptionOfSelectedEffect.class, metadata);
    }

}

