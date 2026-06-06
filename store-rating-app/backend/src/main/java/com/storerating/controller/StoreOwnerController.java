package com.storerating.controller;

import com.storerating.dto.ApiResponse;
import com.storerating.service.StoreOwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/store-owner")
@PreAuthorize("hasRole('STORE_OWNER')")
public class StoreOwnerController {

    @Autowired private StoreOwnerService storeOwnerService;

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getDashboard(
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            return ResponseEntity.ok(ApiResponse.success(
                    storeOwnerService.getDashboard(userDetails.getUsername()), "Dashboard loaded"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}
