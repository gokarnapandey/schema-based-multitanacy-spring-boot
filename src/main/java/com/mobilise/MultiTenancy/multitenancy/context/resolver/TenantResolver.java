package com.mobilise.MultiTenancy.multitenancy.context.resolver;

import org.antlr.v4.runtime.misc.NotNull;

@FunctionalInterface
public interface TenantResolver<T> {
    String resolveTenantId(@NotNull T object);
}
