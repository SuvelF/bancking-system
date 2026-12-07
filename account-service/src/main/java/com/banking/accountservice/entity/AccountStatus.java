package com.banking.accountservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
/**
 * Account Lifecycle status
 */

public enum AccountStatus {

    ACTIVE,
    BLOCKED,
    CLOSED
}