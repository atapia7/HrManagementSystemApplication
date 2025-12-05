package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.sql.DataSource;
import java.sql.Connection;

@RestController
@RequestMapping("/api/debug/users")
@RequiredArgsConstructor
public class DebugController {
    private final AppUserRepository userRepository;
    private final DataSource dataSource;

    @Value
    static class UserInfo {
        Long id;
        String username;
        String email;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserInfo>> getUser(@PathVariable Long id) {
        AppUser user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return ApiResponse.notFound("User not found");
        }
        UserInfo info = new UserInfo(user.getId(), user.getUsername(), user.getEmail());
        return ApiResponse.ok(info);
    }

    @PostMapping("/{id}/sync-username")
    @Transactional
    public ResponseEntity<ApiResponse<UserInfo>> syncUsername(@PathVariable Long id) {
        AppUser user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return ApiResponse.notFound("User not found");
        }

        String email = user.getEmail();
        if (email == null || email.isBlank()) {
            return ApiResponse.badRequest("User has no email to sync");
        }

        // info before
        UserInfo before = new UserInfo(user.getId(), user.getUsername(), user.getEmail());

        int updated = userRepository.updateUsernameNative(id, email);

        // re-fetch
        AppUser afterUser = userRepository.findById(id).orElse(null);
        UserInfo after = afterUser == null ? before : new UserInfo(afterUser.getId(), afterUser.getUsername(), afterUser.getEmail());

        if (updated <= 0) {
            return ApiResponse.error(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR, "Failed to update username", "updatedRows=" + updated);
        }

        return ApiResponse.ok(after);
    }

    @GetMapping("/db/url")
    public ResponseEntity<ApiResponse<String>> getDatasourceUrl() {
        try (Connection conn = dataSource.getConnection()) {
            String url = conn.getMetaData().getURL();
            return ApiResponse.ok(url);
        } catch (Exception e) {
            return ApiResponse.error(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR, "Cannot get datasource URL", e.getMessage());
        }
    }
}
