package com.example.hairbackend.domain.user.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.editor.entity.EditorRequest;
import com.example.hairbackend.domain.payment.entity.PaymentRecord;
import com.example.hairbackend.domain.report.entity.FaceAnalysisReport;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@NoArgsConstructor
@Entity
public class User extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long id;
    private String name;
    private String paymentId;
    @JsonIgnore
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "authorities")
    @JsonIgnore
    private Role authorities;

    @Embedded
    private DeviceInfo deviceInfo;

    @OneToOne(mappedBy = "user")
    private PrivacyPolicyAgreement privacyPolicyAgreement;

    private String phoneNumber;

    @OneToMany(mappedBy = "user")
    private final List<FaceAnalysisReport> faceAnalysisReportList = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    private final List<EditorRequest> editorRequests = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    private final List<PaymentRecord> paymentRecords = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(name = "language")
    private Language language;

    @Builder
    public User(String name, String paymentId, String password, Role authorities, DeviceInfo deviceInfo, Language language) {
        this.name = name;
        this.paymentId = paymentId;
        this.password = password;
        this.authorities = authorities;
        this.deviceInfo = deviceInfo;
        this.language = language;
    }

    public Language getLanguage(){
        if (this.language == null){
            return Language.KO;
        }
        return this.language;
    }

    public User updatePassword(String password){
        this.password = password;
        return this;
    }

    // 따라서 사용자 검사 결과인 UserFaceAnalysisResults 를 연결
    public void addFaceAnalysisReport(FaceAnalysisReport faceAnalysisReport) {
        this.faceAnalysisReportList.add(faceAnalysisReport);
        faceAnalysisReport.setUser(this);
    }

    public String getToken(){
        return deviceInfo.getToken();
    }

    public User updatePhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
        return this;
    }

    public User updateToken(String token){
        this.deviceInfo.token = token;
        return this;
    }

    public User updatePaymentId(String paymentId){
        this.paymentId = paymentId;
        return this;
    }


    public static User anonymousUser(DeviceInfo deviceInfo,Language language, String paymentId){
        String name = String.valueOf(UUID.randomUUID());
        return User.builder()
                .name(name)
                .paymentId(paymentId)
                .authorities(Role.ANONYMOUS)
                .deviceInfo(deviceInfo)
                .language(language)
                .build();
    }
}
