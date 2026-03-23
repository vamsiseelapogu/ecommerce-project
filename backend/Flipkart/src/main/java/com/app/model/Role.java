package com.app.model;

/**
 * Enum representing user roles for Role-Based Access Control (RBAC).
 * ROLE_ADMIN: Can create, update, and delete products.
 * ROLE_USER:  Can only view products.
 */
public enum Role {
    ROLE_ADMIN,
    ROLE_USER
}
