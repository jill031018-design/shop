package com.human.shop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jmx.export.annotation.ManagedAttribute;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.human.shop.service.ProductService;
import com.human.shop.vo.ProductFileVO;
import com.human.shop.vo.ProductPageVO;
import com.human.shop.vo.ProductVO;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
public class ProductController {
    @Autowired
    private ProductService productService;
    
    //상품 목록 화면
    @GetMapping("/products/admin")
    public String getMethodName(@ModelAttribute ProductPageVO productPageVO,Model model) {
        int totalCount = productService.getCount();
        productPageVO.pageInfo(totalCount);
        List<ProductVO> productlist = productService.getProductList(productPageVO);
        
        model.addAttribute("products", productlist);
        model.addAttribute("productPageVO", productPageVO);
        return "product/admin";
    }

    //상품 등록 화면
    @GetMapping("/products/register")
    public String productRegister() {
        return "product/register";
    }

    //상품 등록 -> 목록에 삼품 추가된 화면
    @PostMapping("/products")
    public String postMethodName(
        @ModelAttribute ProductVO productVO,
        @RequestParam("files") MultipartFile[] files
    ) {
        // System.out.println(productVO);
        productService.insertProduct(productVO,files);
        return "redirect:/products/admin";
    }
    
    //상품 상세 조회
    @GetMapping("/products/{id}")
    public String productDetail(@PathVariable("id") Long id,Model model) {
        model.addAttribute("product", productService.detailProduct(id));
        return "product/detail";
    }

    //상품 수정 화면 출력
    @GetMapping("/products/update/{id}")
    public String productEdit(@PathVariable("id") Long id,Model model) {
        model.addAttribute("product", productService.detailProduct(id));
        return "product/update";
    }

    //상품 수정 -> 수정된 목록으로 이동
    @PostMapping("/products/update")
    public String productUpdate(@ModelAttribute ProductVO productVO) {
        productService.updateProduct(productVO);
        return "redirect:/products/admin";
    }

    //상품 삭제 
    @GetMapping("/products/delete/{id}")
    public String getMethodName(@PathVariable("id") Long id) {
        productService.deleteProduct(id);
        return "redirect:/products/admin";
    }
}
