package com.example.hairbackend.domain.payment.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.user.entity.User;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Getter
@NoArgsConstructor
@Entity
public class PaymentRecord extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payment_record_id")
    private Long id;
    private String type;
    private String productId;
    private String eventId;
    private String paymentId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Builder
    public PaymentRecord(String type, String productId, String eventId, String paymentId, User user) {
        this.type = type;
        this.productId = productId;
        this.eventId = eventId;
        this.paymentId = paymentId;
        this.user = user;
    }
}
