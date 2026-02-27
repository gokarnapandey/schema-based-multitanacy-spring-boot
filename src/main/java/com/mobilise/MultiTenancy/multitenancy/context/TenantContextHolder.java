package com.mobilise.MultiTenancy.multitenancy.context;

import com.mobilise.MultiTenancy.multitenancy.exceptions.TenantNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

@Slf4j
public class TenantContextHolder {

    private static final ThreadLocal<String> tenantIdentifier = new ThreadLocal<>();

    private TenantContextHolder(){}

    public static void setTenantIdentifier(String tenant) {
        Assert.hasText(tenant, "tenant cannot be empty");
        log.trace("Setting current tenant to: {}", tenant);
        tenantIdentifier.set(tenant);
    }

    public static String getTenantTIdentifier(){
        return tenantIdentifier.get();
    }

    public static String getRequiredTenantIdentifier(){
        var tenant  = getTenantTIdentifier();
        if(!StringUtils.hasText(tenant)) throw new TenantNotFoundException("N tenant found in the current context");
        return tenant;
    }

    public static void clear(){
        log.trace("Clearing the current tenant");
        tenantIdentifier.remove();
    }
}
