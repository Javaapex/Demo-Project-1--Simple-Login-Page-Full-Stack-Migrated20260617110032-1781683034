package com.example.demoproject1loginpage;

import com.example.demoproject1loginpage.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserTest {

    @Mock
    private User user;

    @BeforeEach
    void setup() {
        user = new User();
    }

    @Test
    void testGetId() {
        // Test happy path
        user.setId(1L);
        assertThat(user.getId()).isEqualTo(1L);

        // Test null input
        user.setId(null);
        assertThrows(NullPointerException.class, user::getId);

        // Test empty input
        user.setId(0L);
        assertThat(user.getId()).isEqualTo(0L);
    }

    @Test
    void testSetId() {
        // Test happy path
        user.setId(1L);
        assertThat(user.getId()).isEqualTo(1L);

        // Test null input
        user.setId(null);
        assertThat(user.getId()).isNull();

        // Test empty input
        user.setId(0L);
        assertThat(user.getId()).isEqualTo(0L);
    }

    @Test
    void testGetUsername() {
        // Test happy path
        user.setUsername("test");
        assertThat(user.getUsername()).isEqualTo("test");

        // Test null input
        user.setUsername(null);
        assertThrows(NullPointerException.class, user::getUsername);

        // Test empty input
        user.setUsername("");
        assertThat(user.getUsername()).isEqualTo("");
    }

    @Test
    void testSetUsername() {
        // Test happy path
        user.setUsername("test");
        assertThat(user.getUsername()).isEqualTo("test");

        // Test null input
        user.setUsername(null);
        assertThat(user.getUsername()).isNull();

        // Test empty input
        user.setUsername("");
        assertThat(user.getUsername()).isEqualTo("");
    }

    @Test
    void testGetPassword() {
        // Test happy path
        user.setPassword("test");
        assertThat(user.getPassword()).isEqualTo("test");

        // Test null input
        user.setPassword(null);
        assertThrows(NullPointerException.class, user::getPassword);

        // Test empty input
        user.setPassword("");
        assertThat(user.getPassword()).isEqualTo("");
    }

    @Test
    void testSetPassword() {
        // Test happy path
        user.setPassword("test");
        assertThat(user.getPassword()).isEqualTo("test");

        // Test null input
        user.setPassword(null);
        assertThat(user.getPassword()).isNull();

        // Test empty input
        user.setPassword("");
        assertThat(user.getPassword()).isEqualTo("");
    }
}