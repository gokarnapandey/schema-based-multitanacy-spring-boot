package com.mobilise.MultiTenancy.multitenancy.filter;

import com.mobilise.MultiTenancy.multitenancy.exceptions.TenantResolutionException;
import com.mobilise.MultiTenancy.multitenancy.context.TenantContextHolder;
import com.mobilise.MultiTenancy.multitenancy.context.resolver.HttpHeaderTenantResolver;
import com.mobilise.MultiTenancy.multitenancy.tenantDetails.TenantDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class TenantContextFilter extends OncePerRequestFilter {

    private final HttpHeaderTenantResolver httpHeaderTenantResolver;
    private final TenantDetailsService tenantDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        var tenantIdentifier = httpHeaderTenantResolver.resolveTenantId(request);
        if(StringUtils.hasText(tenantIdentifier) &&  isTenantValid(tenantIdentifier)){
            TenantContextHolder.setTenantIdentifier(tenantIdentifier);
            log.trace("%s  : Tenant Set to TenantContextHolder", tenantIdentifier);
        }else
            throw new TenantResolutionException("A valid tenant must be specified for requests to %s".formatted(request.getRequestURI()));
        try{ filterChain.doFilter(request, response);}
        finally {clear();}
    }

    private boolean isTenantValid(String tenantIdentifier) {
        var tenantDetails = tenantDetailsService.loadTenantByIdentifier(tenantIdentifier);
        return tenantDetails != null && tenantDetails.enabled();
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {

        String path = request.getRequestURI();

        return path.startsWith("/h2-console")
                || path.startsWith("/actuator")
                || path.startsWith("/favicon.ico")
                || path.startsWith("/error");
    }

    private void clear() {
        MDC.remove("tenantId");
        TenantContextHolder.clear();
    }
}
