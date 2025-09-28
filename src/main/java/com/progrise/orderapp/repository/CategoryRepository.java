package com.progrise.orderapp.repository;

import com.progrise.orderapp.model.Categories;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * CategoryRepository
 *
 * <p>Category エンティティに対する CRUD 操作を提供するリポジトリインターフェース。</p>
 *
 * @author USER
 * @created 2025-09-28
 * @updated 2025-09-28
 */
public interface CategoryRepository extends JpaRepository<Categories, Long> {
}
