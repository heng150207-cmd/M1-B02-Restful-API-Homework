package kh.edu.istad.m1b02restfulapi.service.impl;

import kh.edu.istad.m1b02restfulapi.dto.CategoryCreateRequest;
import kh.edu.istad.m1b02restfulapi.dto.CategoryResponse;
import kh.edu.istad.m1b02restfulapi.model.Category;
import kh.edu.istad.m1b02restfulapi.repository.CategoryRepsitory;
import kh.edu.istad.m1b02restfulapi.service.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepsitory categoryRepository;

    @Override
    public CategoryResponse create(CategoryCreateRequest categoryCreateRequest) {
        // 1. Mapping data from dto to domain model
        Category category = new Category();
        category.setName(categoryCreateRequest.name());
        category.setIcon(categoryCreateRequest.icon());

        // 2. Save data
        Category savedCategory = categoryRepository.save(category);
        log.info("After saving category: {}", savedCategory.getId());

        // 3. Map data from domain model to dto
        return toResponse(savedCategory);
    }

    @Override
    public void deleteById(Integer id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Category not found");
        }
        categoryRepository.deleteById(id);
    }

    @Override
    public List<CategoryResponse> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public CategoryResponse getById(Integer id) {
        return categoryRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Category not found"));
    }

    private CategoryResponse toResponse(Category category) {
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .icon(category.getIcon())
                .build();
    }
}