package com.example.hairbackend.domain.user.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    @Test
    public void testBuilder() {
        User user = User.builder()
                .name("sevin")
                .password("password")
                .authorities(Role.USER)
                .build();

        assertEquals("sevin", user.getName());
        assertEquals("password", user.getPassword());
        assertEquals(Role.USER, user.getAuthorities());
    }

    @Test
    public void testAnonymousUser() {

        User anonymousUser = User.anonymousUser(DeviceInfo.from("토큰"),Language.KO);

        assertEquals(Role.ANONYMOUS, anonymousUser.getAuthorities());

    }
}