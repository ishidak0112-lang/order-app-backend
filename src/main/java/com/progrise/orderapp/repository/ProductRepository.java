package com.progrise.orderapp.repository;

import com.progrise.orderapp.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 商品リポジトリ。
 * <p>
 * Product エンティティに対する DB アクセス処理を提供する。
 * JpaRepository を継承することで基本的な CRUD 操作が利用可能。
 * </p>
 */
public interface ProductRepository extends JpaRepository<Products, Long> {
}
