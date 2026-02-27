package com.mobilise.MultiTenancy.multitenancy.context.resolver;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

@Component
public class HttpHeaderTenantResolver implements TenantResolver<HttpServletRequest>{

    private static final String TENANT_HEADER = "X-TenantId";

    @Override
    public String resolveTenantId(HttpServletRequest request) {
        System.out.println("Incoming X-TenantID: "+request.getHeader(TENANT_HEADER));
        return request.getHeader(TENANT_HEADER);
    }
}
