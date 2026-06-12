package io.student.rangiffler.service;

import io.student.rangiffler.config.Config;
import io.student.rangiffler.model.UserDbRecord;
import io.student.rangiffler.model.UserJson;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.sql.PreparedStatement;
import java.util.Optional;
import java.util.UUID;

public class UsersDbClient implements UsersClient {

    private static final Config CFG = Config.getInstance();

    private final PasswordEncoder passwordEncoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();

    @Override
    public UserJson createUser(String username, String password) {

        final JdbcTemplate jdbcTemplate = new JdbcTemplate(
                new SingleConnectionDataSource(
                        CFG.authJdbcUrl(),
                        CFG.dbUsername(),
                        CFG.dbPassword(),
                        false
                )
        );

        final UUID userId = UUID.randomUUID();
        UserDbRecord userDbrecord = new UserDbRecord();
        userDbrecord.setId(userId);
        userDbrecord.setUsername(username);
        userDbrecord.setPassword(passwordEncoder.encode(password));

        jdbcTemplate.update(
                con -> {
                    PreparedStatement ps = con.prepareStatement(
                            """ 
                                    INSERT INTO user (id, username, password, enabled, account_non_expired, account_non_locked, credentials_non_expired)
                                    VALUES (UUID_TO_BIN(?, true), ?, ?, 1, 1, 1, 1)
                                    """
                    );
                    ps.setString(1, userId.toString());
                    ps.setString(2, username);
                    ps.setString(3, passwordEncoder.encode(password));
                    return ps;
                }
        );
        return new UserJson(
                userId,
                username,
                null,
                null,
                null,
                null,
                null);
    }

    @Override
    public Optional<UserJson> findUserName(String username) {
        try {
            final JdbcTemplate jdbcTemplate = new JdbcTemplate(
                    new SingleConnectionDataSource(
                            CFG.authJdbcUrl(),
                            CFG.dbUsername(),
                            CFG.dbPassword(),
                            false
                    )
            );
            return Optional.ofNullable(jdbcTemplate.queryForObject(
                    """
                                    SELECT BIN_TO_UUID(id, true) AS id_str,
                                           username,
                                           password,
                                           enabled,
                                           account_non_expired,
                                           account_non_locked,
                                           credentials_non_expired
                                    FROM user
                                    WHERE username = ?
                            """,
                    (rs, num) -> new UserJson(
                            UUID.fromString(rs.getString("id_str")),
                            rs.getString("username"),
                            rs.getString("password"),
                            null,
                            null,
                            null,
                            null
                    ),
                    username
            ));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (DataAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteUserIfExists(String username) {
        try {
            final JdbcTemplate jdbcTemplate = new JdbcTemplate(
                    new SingleConnectionDataSource(
                            CFG.authJdbcUrl(),
                            CFG.dbUsername(),
                            CFG.dbPassword(),
                            false
                    )
            );

            Optional<UserJson> foundUser = findUserName(username);
            if (foundUser.isPresent()) {
                jdbcTemplate.update(
                        """
                                DELETE FROM authority WHERE user_id = UUID_TO_BIN(?, true)
                                """,
                        foundUser.get().id().toString()
                );
                jdbcTemplate.update(
                        """
                                DELETE FROM `user` WHERE username = ?
                                """,
                        username
                );
            }
        } catch (DataAccessException e) {
            throw new RuntimeException(e);
        }
    }

}
