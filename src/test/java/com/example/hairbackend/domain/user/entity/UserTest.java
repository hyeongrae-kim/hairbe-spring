package com.example.hairbackend.domain.user.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
//
    @BeforeEach
    private void beforeEach() {
        System.out.println("@BeforeEach 찾음");
    }

    @Test
    private void subTest() {
        System.out.println("못찾음..");
    }

    @Test
    private void priTest() {
        System.out.println("test");
    }

    @Test
    public void pubTest() {
        System.out.println("test2");
    }
//
//    @Test
//    public void testAnonymousUser() {
//
//        User anonymousUser = User.anonymousUser(DeviceInfo.from("토큰"),Language.KO);
//
//        assertEquals(Role.ANONYMOUS, anonymousUser.getAuthorities());
//
//    }
}