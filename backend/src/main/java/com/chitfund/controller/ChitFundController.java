package com.chitfund.controller;

import com.chitfund.dto.ChitFundDTO;
import com.chitfund.service.ChitFundService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.chitfund.security.UserPrincipal;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/chit-funds")
@Tag(name = "Chit Funds", description = "Chit fund management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class ChitFundController {

    @Autowired
    private ChitFundService chitFundService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Create a new chit fund")
    public ResponseEntity<ChitFundDTO> createChitFund(@Valid @RequestBody ChitFundDTO chitFundDTO, Authentication authentication) {
        UserPrincipal principal = (UserPrincipal) authentication.getPrincipal();
        ChitFundDTO created = chitFundService.createChitFund(chitFundDTO, principal.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    @Operation(summary = "Get all chit funds")
    public ResponseEntity<List<ChitFundDTO>> getAllChitFunds() {
        List<ChitFundDTO> chitFunds = chitFundService.getAllChitFunds();
        return ResponseEntity.ok(chitFunds);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get chit fund by ID")
    public ResponseEntity<ChitFundDTO> getChitFundById(@PathVariable Long id) {
        ChitFundDTO chitFund = chitFundService.getChitFundById(id);
        return ResponseEntity.ok(chitFund);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get chit funds by user")
    public ResponseEntity<List<ChitFundDTO>> getChitFundsByUser(@PathVariable Long userId) {
        List<ChitFundDTO> chitFunds = chitFundService.getChitFundsByUser(userId);
        return ResponseEntity.ok(chitFunds);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Update chit fund")
    public ResponseEntity<ChitFundDTO> updateChitFund(@PathVariable Long id, @Valid @RequestBody ChitFundDTO chitFundDTO) {
        ChitFundDTO updated = chitFundService.updateChitFund(id, chitFundDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Delete chit fund")
    public ResponseEntity<Void> deleteChitFund(@PathVariable Long id) {
        chitFundService.deleteChitFund(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/test/auth")
    @Operation(summary = "Test endpoint - shows current user info and authorities")
    public ResponseEntity<?> testAuth(Authentication authentication) {
        if (authentication == null) {
            return ResponseEntity.ok(java.util.Map.of("error", "No authentication found"));
        }
        
        UserPrincipal principal = null;
        if (authentication.getPrincipal() instanceof UserPrincipal) {
            principal = (UserPrincipal) authentication.getPrincipal();
        }
        
        return ResponseEntity.ok(java.util.Map.of(
            "authenticated", authentication.isAuthenticated(),
            "principal_type", authentication.getPrincipal().getClass().getSimpleName(),
            "principal_name", authentication.getName(),
            "user_id", principal != null ? principal.getId() : "N/A",
            "user_email", principal != null ? principal.getEmail() : "N/A",
            "user_role", principal != null ? principal.getRole() : "N/A",
            "authorities", authentication.getAuthorities().stream()
                .map(a -> a.getAuthority())
                .toList(),
            "has_role_admin", authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))
        ));
    }
}
