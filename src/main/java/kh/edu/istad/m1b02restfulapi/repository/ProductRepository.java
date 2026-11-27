package kh.edu.istad.m1b02restfulapi.repository;

import kh.edu.istad.m1b02restfulapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {
}
