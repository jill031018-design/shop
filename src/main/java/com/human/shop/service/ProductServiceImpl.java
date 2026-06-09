package com.human.shop.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.human.shop.mapper.ProductFileMapper;
import com.human.shop.mapper.ProductMapper;
import com.human.shop.util.FileUploadUtil;
import com.human.shop.util.ProdustFileUtil;
import com.human.shop.vo.ProductFileVO;
import com.human.shop.vo.ProductPageVO;
import com.human.shop.vo.ProductVO;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService{

    private final ProductMapper productMapper;
    private final ProductFileMapper productFileMapper;

    @Override
    public List<ProductVO> getProductList(ProductPageVO productPageVO) {
        List<ProductVO> productList=productMapper.selectProductList(productPageVO);
        return productList;
    }

    @Override
    public void insertProduct(ProductVO productVO,MultipartFile[] files) {
        productMapper.insertProduct(productVO);
        Long productId = productVO.getId();
        String uploadPath = "c:/upload2";
        List<ProductFileVO> fileList = ProdustFileUtil.saveFiles(files, uploadPath);

        for(ProductFileVO f:fileList){
            f.setProductId(productId);
            productFileMapper.insertFile(f);
        }
    }

    @Override
    public ProductVO detailProduct(Long id) {
        ProductVO productVO = productMapper.getProductById(id);
        List<ProductFileVO> plist = productFileMapper.findByProductId(id);
        return productVO;
    }

    @Override
    public void updateProduct(ProductVO productVO) {
        productMapper.updateById(productVO);
    }

    @Override
    public void deleteProduct(Long id) {
        
       productMapper.deleteById(id);
    }

    @Override
    public int getCount() {
        return productMapper.getCount();
    }
}
