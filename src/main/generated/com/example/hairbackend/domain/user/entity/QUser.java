package com.example.hairbackend.domain.user.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUser is a Querydsl query type for User
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUser extends EntityPathBase<User> {

    private static final long serialVersionUID = 1148573808L;

    public static final QUser user = new QUser("user");

    public final com.example.hairbackend.domain.common.QBaseEntity _super = new com.example.hairbackend.domain.common.QBaseEntity(this);

    public final EnumPath<Role> authorities = createEnum("authorities", Role.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createdDate = _super.createdDate;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> modifiedDate = _super.modifiedDate;

    public final StringPath name = createString("name");

    public final StringPath password = createString("password");

    public final StringPath phoneNumber = createString("phoneNumber");

    public final ListPath<com.example.hairbackend.domain.report.entity.UserFaceAnalysisResults, com.example.hairbackend.domain.report.entity.QUserFaceAnalysisResults> userFaceAnalysisResultsList = this.<com.example.hairbackend.domain.report.entity.UserFaceAnalysisResults, com.example.hairbackend.domain.report.entity.QUserFaceAnalysisResults>createList("userFaceAnalysisResultsList", com.example.hairbackend.domain.report.entity.UserFaceAnalysisResults.class, com.example.hairbackend.domain.report.entity.QUserFaceAnalysisResults.class, PathInits.DIRECT2);

    public QUser(String variable) {
        super(User.class, forVariable(variable));
    }

    public QUser(Path<? extends User> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUser(PathMetadata metadata) {
        super(User.class, metadata);
    }

}

