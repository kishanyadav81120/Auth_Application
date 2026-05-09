package com.kishan.AuthenticationBackendApplication.DTO;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoleDto
{
    private UUID id;
    private String name;
}
