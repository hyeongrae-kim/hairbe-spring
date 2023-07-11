package com.example.hairbackend.domain.report.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QEffectOfStyle is a Querydsl query type for EffectOfStyle
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QEffectOfStyle extends EntityPathBase<EffectOfStyle> {

    private static final long serialVersionUID = 1134606779L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QEffectOfStyle effectOfStyle = new QEffectOfStyle("effectOfStyle");

    public final NumberPath<Float> appropriateRatio = createNumber("appropriateRatio", Float.class);

    public final QDescriptionOfEffect descriptionOfEffect;

    public final StringPath effectDetail = createString("effectDetail");

    public final NumberPath<Float> featureBig = createNumber("featureBig", Float.class);

    public final NumberPath<Float> featureNotSmall = createNumber("featureNotSmall", Float.class);

    public final NumberPath<Float> featureSmall = createNumber("featureSmall", Float.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> hairStyle = createEnum("hairStyle", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final NumberPath<Float> isPhiltrumLong = createNumber("isPhiltrumLong", Float.class);

    public final NumberPath<Float> isTempleWide = createNumber("isTempleWide", Float.class);

    public final NumberPath<Float> longFace = createNumber("longFace", Float.class);

    public final NumberPath<Float> longLowerFace = createNumber("longLowerFace", Float.class);

    public final NumberPath<Float> longMidFace = createNumber("longMidFace", Float.class);

    public final NumberPath<Float> longUpperFace = createNumber("longUpperFace", Float.class);

    public final StringPath name = createString("name");

    public final NumberPath<Float> ovalFaceShape = createNumber("ovalFaceShape", Float.class);

    public final NumberPath<Float> roundFaceShape = createNumber("roundFaceShape", Float.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.SentimentType> sentimentType = createEnum("sentimentType", com.example.hairbackend.domain.hair.entity.Enum.SentimentType.class);

    public final NumberPath<Float> shortFace = createNumber("shortFace", Float.class);

    public final NumberPath<Float> shortLowerFace = createNumber("shortLowerFace", Float.class);

    public final NumberPath<Float> shortMidFace = createNumber("shortMidFace", Float.class);

    public final NumberPath<Float> shortUpperFace = createNumber("shortUpperFace", Float.class);

    public final NumberPath<Float> sideCheekBone = createNumber("sideCheekBone", Float.class);

    public final NumberPath<Float> sideJaw = createNumber("sideJaw", Float.class);

    public final EnumPath<com.example.hairbackend.domain.hair.entity.Enum.HairStyle> validOnSpecificLength = createEnum("validOnSpecificLength", com.example.hairbackend.domain.hair.entity.Enum.HairStyle.class);

    public QEffectOfStyle(String variable) {
        this(EffectOfStyle.class, forVariable(variable), INITS);
    }

    public QEffectOfStyle(Path<? extends EffectOfStyle> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QEffectOfStyle(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QEffectOfStyle(PathMetadata metadata, PathInits inits) {
        this(EffectOfStyle.class, metadata, inits);
    }

    public QEffectOfStyle(Class<? extends EffectOfStyle> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.descriptionOfEffect = inits.isInitialized("descriptionOfEffect") ? new QDescriptionOfEffect(forProperty("descriptionOfEffect"), inits.get("descriptionOfEffect")) : null;
    }

}

