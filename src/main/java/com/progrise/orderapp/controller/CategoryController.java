package com.progrise.orderapp.controller;

import com.progrise.orderapp.model.Categories;
import com.progrise.orderapp.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CategoryController
 *
 * <p>カテゴリに関する REST API を提供するコントローラクラス。</p>
 *
 * <p>エンドポイント例: /categories</p>
 *
 */
@RestController
@RequestMapping("/categories")
@CrossOrigin(origins = "http://localhost:5173") // React フロントからのアクセスを許可
public class CategoryController {

    private final CategoryService categoryService;

    /**
     * コンストラクタ
     *
     * @param categoryService CategoryService インスタンス
     */
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    /**
     * 全カテゴリを取得するAPI
     *
     * @return カテゴリリスト
     */
    @GetMapping
    public List<Categories> getCategories() {
        return categoryService.getAllCategories();
    }
}
