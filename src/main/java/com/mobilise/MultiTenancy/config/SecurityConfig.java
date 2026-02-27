package com.mobilise.MultiTenancy.config;

import com.mobilise.MultiTenancy.multitenancy.filter.TenantContextFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration(proxyBeanMethods = false)
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, TenantContextFilter tenantContextFilter)
    throws Exception {
      return http
              .csrf(csrf -> csrf.disable())
              .headers(headers -> headers.frameOptions(frame -> frame.disable()))
              .authorizeHttpRequests(
                request -> request.anyRequest().permitAll()
        ).addFilterBefore(tenantContextFilter, BasicAuthenticationFilter.class)
                .build();
    }
}

/*
// for creating the schema if not exists
@Component
@RequiredArgsConstructor
public class SchemaInitializer {

    private final DataSource dataSource;
    private final TenantDetailsService tenantDetailsService;

    @PostConstruct
    public void createSchemas() throws SQLException {

        try (Connection connection = dataSource.getConnection();
             Statement stmt = connection.createStatement()) {

            tenantDetailsService.getAllTenants().forEach(tenant -> {
                try {
                    stmt.execute("CREATE SCHEMA IF NOT EXISTS " + tenant.schema());
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }
}



// For each Tenant:
    1. We will have to create the new schema named whatever the company is there
    2. Inside each schema we will have to create  each and every table:
        For example:
            CREATE SCHEMA DUKES
            SET SCHEMA DUKES --> we are creating the new Schema as dukes here;
            CREATE TABLE USERS (
                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(255),
                age INT
            );
 */
