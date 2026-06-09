package com.human.shop.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.human.shop.vo.ProductPageVO;
import com.human.shop.vo.ProductVO;

@Mapper
public interface ProductMapper {
    List<ProductVO> selectProductList(ProductPageVO productPageVO);
    void insertProduct(ProductVO productVO);
    ProductVO getProductById(Long id);
    void updateById(ProductVO productVO);
    void deleteById(Long id);
    int getCount();
    
}
