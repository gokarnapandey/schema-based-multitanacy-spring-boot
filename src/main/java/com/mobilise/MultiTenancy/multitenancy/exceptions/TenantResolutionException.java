package com.mobilise.MultiTenancy.multitenancy.exceptions;

public class TenantResolutionException extends IllegalStateException {

    public TenantResolutionException(){
        super("Error in trying to resolve the current tenant");
    }

    public TenantResolutionException(String message){
        super(message);
    }
}
