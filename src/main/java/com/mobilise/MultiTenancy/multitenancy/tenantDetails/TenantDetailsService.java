package com.mobilise.MultiTenancy.multitenancy.tenantDetails;

import com.mobilise.MultiTenancy.multitenancy.context.resolver.TenantResolver;

import java.util.List;

public interface TenantDetailsService {
    List<TenantDetails> loadAllTenants();
    TenantDetails loadTenantByIdentifier(String idenfier);
}
