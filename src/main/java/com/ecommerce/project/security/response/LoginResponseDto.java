package com.ecommerce.project.security.response;

import lombok.*;

import java.util.List;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseDto {
    private Long id;
    private String token;
    private String username;
    private List<String> roles;
}
