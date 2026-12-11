package kh.edu.istad.m1b02restfulapi.repository;

import kh.edu.istad.m1b02restfulapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Integer> {
    @Query(
            nativeQuery = true,
            value = """
                SELECT *
                FROM m1_products
                WHERE is_available = ?1 AND quantity > 0
"""
    )
    List<Product> findAvailableProductsUsingSQL(Boolean isAvailable, Integer quantity);

    @Query("""
                SELECT obj
                FROM Product obj
                WHERE obj.isAvailable = :isAvailable AND obj.quantity > :quantity
"""
    )
    List<Product> findAvailableProductsUsingJPQL(Boolean isAvailable, Integer quantity);
}
