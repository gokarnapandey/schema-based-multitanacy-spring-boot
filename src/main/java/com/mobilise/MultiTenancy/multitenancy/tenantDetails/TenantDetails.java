package com.mobilise.MultiTenancy.multitenancy.tenantDetails;

public record TenantDetails(
        String identifier,
        boolean enabled,
        String schema,
        String issuer // if using the keycloak (OAuth)
) {}