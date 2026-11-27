package kh.edu.istad.m1b02restfulapi.service;

import kh.edu.istad.m1b02restfulapi.dto.CategoryCreateRequest;
import kh.edu.istad.m1b02restfulapi.dto.CategoryResponse;

import java.util.List;

public interface CategoryService {

    CategoryResponse create(CategoryCreateRequest request);
    void deleteById(Integer id);
    List<CategoryResponse> getAll();
    CategoryResponse getById(Integer id);
}