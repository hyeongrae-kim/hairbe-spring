package com.example.hairbackend.infrastructure.user.repository;

import com.example.hairbackend.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface JpaUserRepository extends JpaRepository<User, Long> {
    Optional<User> findByName(String name);
    boolean existsByName(String name);
    boolean existsByNameAndDeviceInfoToken(String name, String token);
    List<User> findByPrivacyPolicyAgreementAdvertisementConsent(Boolean state);
    @Query("SELECT u.deviceInfo.token FROM User u WHERE u.deviceInfo.token IS NOT NULL AND u.deviceInfo.token <> ''")
    List<String> findTokenAll();
    User findByDeviceInfoToken(String token);
    @Query("SELECT u FROM User u WHERE u.deviceInfo.token = :token ORDER BY u.createdDate DESC")
    List<User> findAllByDeviceInfoTokenOrderByCreatedDateDesc(@Param("token") String token);
}
