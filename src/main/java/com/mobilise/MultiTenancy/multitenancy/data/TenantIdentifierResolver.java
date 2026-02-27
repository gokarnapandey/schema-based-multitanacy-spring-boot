package com.mobilise.MultiTenancy.multitenancy.data;

import com.mobilise.MultiTenancy.multitenancy.context.TenantContextHolder;
import org.hibernate.cfg.AvailableSettings;
import org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import org.springframework.boot.hibernate.autoconfigure.HibernatePropertiesCustomizer;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;

@Component
public class TenantIdentifierResolver implements CurrentTenantIdentifierResolver<String>, HibernatePropertiesCustomizer {

    private static final String DEFAULT_TENANT = "PUBLIC";

    @Override
    public String resolveCurrentTenantIdentifier() {
//        return Objects.requireNonNull(TenantContextHolder.getTenantTIdentifier(), DEFAULT_TENANT);
        String tenant = TenantContextHolder.getTenantTIdentifier();
        String resolved = tenant != null ? tenant : DEFAULT_TENANT;
        System.out.println("Resolved Tenant = " + resolved);
        return resolved;
    }

    @Override
    public boolean validateExistingCurrentSessions() {
        return true;
    }

    @Override
    public void customize(Map<String, Object> hibernateProperties) {
        hibernateProperties.put(AvailableSettings.MULTI_TENANT_IDENTIFIER_RESOLVER, this);
    }
}
