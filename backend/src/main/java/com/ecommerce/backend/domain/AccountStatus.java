package com.ecommerce.backend.domain;

/**
 * AccountStatus
 */
public enum AccountStatus {
 PENDING_VERIFICATION, // Account is created but not yet verified
 ACTIVE, // Account is active and in good standing
 SUSPENDED, // Account is temporarily suspended, posibly due to violations
 DEACTIVATED, // Account is Deactivated, user may have chosen to deactive it
 BANNED, // Account is permanently banned due to severe violations
 CLOSED// Account is permanently closed, possibly at user request
}
