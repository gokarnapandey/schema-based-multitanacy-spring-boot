package com.mobilise.MultiTenancy.multitenancy.config;

import com.mobilise.MultiTenancy.multitenancy.context.TenantContextHolder;
import com.mobilise.MultiTenancy.multitenancy.tenantDetails.TenantDetailsService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationManagerResolver;
import org.springframework.security.oauth2.jwt.JwtDecoders;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@RequiredArgsConstructor
public class TenantAuthenticationManagerResolver implements AuthenticationManagerResolver<HttpServletRequest> {

    private static final Map<String, AuthenticationManager> authManagers = new ConcurrentHashMap<>();
    private final TenantDetailsService tenantDetailsService;

    @Override
    public AuthenticationManager resolve(HttpServletRequest context) {
        var tenantId = TenantContextHolder.getTenantTIdentifier();
        return authManagers.computeIfAbsent(tenantId, this::buildAuthenticationManager);
    }

    private AuthenticationManager buildAuthenticationManager(String tenantId) {
        var issuerUri = tenantDetailsService.loadTenantByIdentifier(tenantId).issuer();
        var jwtAuthenticationprovider = new JwtAuthenticationProvider(JwtDecoders.fromIssuerLocation(issuerUri));
        return jwtAuthenticationprovider::authenticate;
    }
}
