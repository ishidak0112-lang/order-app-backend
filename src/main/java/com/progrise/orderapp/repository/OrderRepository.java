package com.progrise.orderapp.repository;

import com.progrise.orderapp.model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * OrderRepository
 *
 * <p>注文エンティティ {@link Orders} に対するDB操作を提供するリポジトリ。</p>
 */
public interface OrderRepository extends JpaRepository<Orders, String> {
}
