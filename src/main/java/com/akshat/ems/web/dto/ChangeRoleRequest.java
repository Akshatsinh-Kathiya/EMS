package com.akshat.ems.web.dto;

import com.akshat.ems.domain.enums.Role;
import jakarta.validation.constraints.NotNull;

public record ChangeRoleRequest(

        @NotNull(message = "Choose a role.")
        Role role
) {
}
