package com.adish.grahaksensemono.Admin.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDto {

    private Long id;
    private Long sellerId;
    private String productName;
    private String productDescription;
    private BigDecimal price;
    private BigDecimal discount;
    private BigDecimal adminDiscount;
    private List<String> imageUrls;      // built from keys via CloudFront
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
