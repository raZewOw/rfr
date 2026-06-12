package io.student.rangiffler.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.UUID;

@Data
public class UserDbRecord {
        @JsonProperty("id")
        UUID id;
        @JsonProperty("username")
        String username;
        @JsonProperty("password")
        String password;
        @JsonProperty ("enabled")
        int enabled;
        @JsonProperty ("account_non_expired")
        int account_non_expired;
        @JsonProperty ("account_non_locked")
        int account_non_locked;
        @JsonProperty ("credentials_non_expired")
        int credentials_non_expired;
}