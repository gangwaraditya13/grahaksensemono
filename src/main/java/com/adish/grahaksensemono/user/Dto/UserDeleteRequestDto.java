package com.adish.grahaksensemono.user.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDeleteRequestDto {
    private Long userId;
    private String userName;
    private String password;
}
