package com.example.hairbackend.domain.face.entity;

import com.example.hairbackend.domain.user.entity.User;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProcessedFaceValue {

    // 결과보고서를 작성하기 위해 필요한 사용자 얼굴 데이터를 여기서 연산 마친 후 들고 있는다.
    // 이 데이터는... 이것만 있으면 추가적인 연산 없이 조회만으로 결과보고서를 작성할 수 있다.

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "processed_face_value_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;


}
