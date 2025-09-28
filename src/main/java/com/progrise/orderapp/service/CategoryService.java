package com.progrise.orderapp.service;

import com.progrise.orderapp.model.Categories;
import com.progrise.orderapp.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * CategoryService
 *
 * <p>カテゴリに関するビジネスロジックを提供するサービスクラス。</p>
 *
 * @author USER
 * @created 2025-09-28
 * @updated 2025-09-28
 */
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    /**
     * コンストラクタ
     *
     * @param categoryRepository CategoryRepository インスタンス
     */
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    /**
     * 全カテゴリを取得する
     *
     * @return カテゴリリスト
     */
    public List<Categories> getAllCategories() {
        return categoryRepository.findAll();
    }
}
