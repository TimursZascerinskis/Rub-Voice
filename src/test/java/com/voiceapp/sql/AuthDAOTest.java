package com.voiceapp.sql;

import com.voiceapp.database.DatabaseConnection;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.UUID;

import static org.junit.Assert.*;

public class AuthDAOTest {

    private AuthDAO authDAO;
    private String username;
    private String email;
    private String password;

    @Before
    public void setUp() {
        authDAO = new AuthDAO();

        String uniqueId = UUID.randomUUID().toString().substring(0, 8);

        username = "test_" + uniqueId;
        email = username + "@example.com";
        password = "testPassword123";
    }

    @After
    public void tearDown() throws Exception {
        String sql = "DELETE FROM users WHERE username = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.executeUpdate();
        }
    }

    @Test
    public void testRegisterUser() throws Exception {
        authDAO.register(username, email, password);

        String sql = "SELECT * FROM users WHERE username = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {
                assertTrue(result.next());
                assertEquals(email, result.getString("email"));
            }
        }
    }

    @Test
    public void testLoginWithUsername() throws Exception {
        authDAO.register(username, email, password);

        int userId = authDAO.login(username, password);

        assertTrue(userId > 0);
    }

    @Test
    public void testLoginWithEmail() throws Exception {
        authDAO.register(username, email, password);

        int userId = authDAO.login(email, password);

        assertTrue(userId > 0);
    }

    @Test
    public void testLoginWithWrongPassword() throws Exception {
        authDAO.register(username, email, password);

        int userId = authDAO.login(username, "wrongPassword");

        assertEquals(-1, userId);
    }

    @Test
    public void testLoginWithNonexistentUser() throws Exception {
        int userId = authDAO.login("nonexistent_user", password);

        assertEquals(-1, userId);
    }
}
