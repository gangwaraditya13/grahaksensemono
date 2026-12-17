package com.adish.grahaksensemono.Admin.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductAdminDiscountDto {
    private Long adminId;
    private Long productId;
    private BigDecimal discount;
}
