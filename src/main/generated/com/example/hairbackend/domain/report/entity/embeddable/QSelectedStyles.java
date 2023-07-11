package com.example.hairbackend.domain.report.entity.embeddable;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QSelectedStyles is a Querydsl query type for SelectedStyles
 */
@Generated("com.querydsl.codegen.DefaultEmbeddableSerializer")
public class QSelectedStyles extends BeanPath<SelectedStyles> {

    private static final long serialVersionUID = 439915416L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QSelectedStyles selectedStyles = new QSelectedStyles("selectedStyles");

    public final QRecommendedStyles recommendedStyles;

    public final QStylesToAvoid stylesToAvoid;

    public QSelectedStyles(String variable) {
        this(SelectedStyles.class, forVariable(variable), INITS);
    }

    public QSelectedStyles(Path<? extends SelectedStyles> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QSelectedStyles(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QSelectedStyles(PathMetadata metadata, PathInits inits) {
        this(SelectedStyles.class, metadata, inits);
    }

    public QSelectedStyles(Class<? extends SelectedStyles> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.recommendedStyles = inits.isInitialized("recommendedStyles") ? new QRecommendedStyles(forProperty("recommendedStyles")) : null;
        this.stylesToAvoid = inits.isInitialized("stylesToAvoid") ? new QStylesToAvoid(forProperty("stylesToAvoid")) : null;
    }

}

