package com.progrise.orderapp.controller;

import com.progrise.orderapp.model.Products;
import com.progrise.orderapp.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品コントローラ。
 * <p>
 * 商品に関する REST API を提供する。
 * </p>
 */
@RestController
public class ProductController {

    private final ProductService productService;

    /**
     * コンストラクタ。
     *
     * @param productService 商品サービス
     */
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * 全商品を取得するエンドポイント。
     *
     * @return 商品リスト
     */
    @GetMapping("/products")
    public List<Products> getAllProducts() {
        return productService.getAllProducts();
    }
}
