package com.example.hairbackend.domain.report.entity.embeddable;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QStylesToAvoid is a Querydsl query type for StylesToAvoid
 */
@Generated("com.querydsl.codegen.DefaultEmbeddableSerializer")
public class QStylesToAvoid extends BeanPath<StylesToAvoid> {

    private static final long serialVersionUID = -1229718307L;

    public static final QStylesToAvoid stylesToAvoid = new QStylesToAvoid("stylesToAvoid");

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> secondWorstStyle = createEnum("secondWorstStyle", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final StringPath secondWorstWasEffectedBy = createString("secondWorstWasEffectedBy");

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> worstStyle = createEnum("worstStyle", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final StringPath worstWasEffectedBy = createString("worstWasEffectedBy");

    public QStylesToAvoid(String variable) {
        super(StylesToAvoid.class, forVariable(variable));
    }

    public QStylesToAvoid(Path<? extends StylesToAvoid> path) {
        super(path.getType(), path.getMetadata());
    }

    public QStylesToAvoid(PathMetadata metadata) {
        super(StylesToAvoid.class, metadata);
    }

}

