package com.human.shop.vo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ProductFileVO {
    private Long id;
    private Long productId;
    private String originalName;
    private String savedName;
    private String filePath;
    private Long fileSize;
}
