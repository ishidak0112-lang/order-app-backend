package com.progrise.orderapp.service;

import com.progrise.orderapp.model.Orders;
import com.progrise.orderapp.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * OrderService
 *
 * <p>注文に関するビジネスロジックを提供するサービスクラス。</p>
 */
@Service
public class OrderService {

    private final OrderRepository orderRepository;

    /**
     * コンストラクタインジェクション
     *
     * @param orderRepository 注文リポジトリ
     */
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    /**
     * すべての注文を取得する。
     *
     * @return 注文リスト
     */
    public List<Orders> findAll() {
        return orderRepository.findAll();
    }
}
