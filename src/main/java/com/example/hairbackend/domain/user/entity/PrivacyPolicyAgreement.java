package com.example.hairbackend.domain.user.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor
public class PrivacyPolicyAgreement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private Boolean advertisementConsent;
    private Boolean privacyPolicyConsent;

    @Builder
    public PrivacyPolicyAgreement(Boolean advertisementConsent, Boolean privacyPolicyConsent, User user){
        this.advertisementConsent = advertisementConsent;
        this.privacyPolicyConsent = privacyPolicyConsent;
        this.user = user;
    }

    public void update(User user){
        this.user = user;
    }

    public void updateConsent(PrivacyPolicyAgreement privacyPolicyAgreement){
        this.advertisementConsent = privacyPolicyAgreement.getAdvertisementConsent();
        this.privacyPolicyConsent = privacyPolicyAgreement.getAdvertisementConsent();
    }

}
