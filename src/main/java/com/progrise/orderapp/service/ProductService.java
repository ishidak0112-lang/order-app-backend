package com.progrise.orderapp.service;

import com.progrise.orderapp.model.Products;
import com.progrise.orderapp.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 商品サービスクラス。
 * <p>
 * ビジネスロジックを実装し、Controller から呼び出される。
 * </p>
 */
@Service
public class ProductService {
    private final ProductRepository productRepository;

    /**
     * コンストラクタ。
     *
     * @param productRepository 商品リポジトリ
     */
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * 全商品のリストを取得する。
     *
     * @return 商品リスト
     */
    public List<Products> getAllProducts() {
        return productRepository.findAll();
    }
}
