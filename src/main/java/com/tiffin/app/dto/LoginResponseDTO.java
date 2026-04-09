package com.tiffin.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDTO {
	private Long id;
    private String name;
    private String email;
    private String phone;
    private String token;
}

