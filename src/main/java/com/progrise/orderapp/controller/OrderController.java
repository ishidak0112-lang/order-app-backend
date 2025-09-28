package com.progrise.orderapp.controller;

import com.progrise.orderapp.model.Orders;
import com.progrise.orderapp.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * OrderController
 *
 * <p>注文に関する REST API を提供するコントローラ。</p>
 */
@RestController
public class OrderController {

    private final OrderService orderService;

    /**
     * コンストラクタインジェクション
     *
     * @param orderService 注文サービス
     */
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    /**
     * 全注文を取得するAPI。
     *
     * @return 注文リスト
     */
    @GetMapping("/orders")
    public List<Orders> getOrders() {
        return orderService.findAll();
    }
}
