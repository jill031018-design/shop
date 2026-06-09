package com.human.shop.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.human.shop.vo.BoardVO;
import com.human.shop.vo.ProductPageVO;
import com.human.shop.vo.ProductVO;

public interface ProductService {
    List<ProductVO> getProductList(ProductPageVO productPageVO);
    void insertProduct(ProductVO productVO,MultipartFile[] files);
    ProductVO detailProduct(Long id);
    void updateProduct(ProductVO productVO);
    void deleteProduct(Long id);
    int getCount();
    
}
