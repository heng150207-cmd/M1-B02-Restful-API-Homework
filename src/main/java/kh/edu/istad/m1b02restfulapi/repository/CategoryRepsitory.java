package kh.edu.istad.m1b02restfulapi.repository;

import kh.edu.istad.m1b02restfulapi.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepsitory extends JpaRepository <Category,Integer> {
}
