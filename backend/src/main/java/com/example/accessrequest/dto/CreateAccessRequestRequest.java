package com.example.accessrequest.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateAccessRequestRequest {
    @NotBlank(message = "Account is required")
    private String account;

    @NotBlank(message = "Entitlement is required")
    private String entitlement;

    @NotBlank(message = "Justification is required")
    private String justification;

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getEntitlement() {
        return entitlement;
    }

    public void setEntitlement(String entitlement) {
        this.entitlement = entitlement;
    }

    public String getJustification() {
        return justification;
    }

    public void setJustification(String justification) {
        this.justification = justification;
    }
}
