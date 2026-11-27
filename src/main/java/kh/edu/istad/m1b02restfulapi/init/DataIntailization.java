package kh.edu.istad.m1b02restfulapi.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.m1b02restfulapi.model.Category;
import kh.edu.istad.m1b02restfulapi.model.User;
import kh.edu.istad.m1b02restfulapi.repository.CategoryRepsitory;
import kh.edu.istad.m1b02restfulapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataIntailization {

    private final UserRepository userRepository;
    private final CategoryRepsitory categoryRepository;

    @PostConstruct
    void init() {
        initUsers();
        initCategories();
    }

    private void initUsers() {
        if (userRepository.count() == 0) {
            User user = new User();
            user.setFullName("Adminstrator");
            user.setUsername("admin");
            user.setPassword("qwer");
            user.setIsActive(true);

            User user2 = new User();
            user2.setFullName("Editor");
            user2.setUsername("editor");
            user2.setPassword("qwer");
            user2.setIsActive(true);

            User user3 = new User();
            user3.setFullName("Chin Lyheng");
            user3.setUsername("lyheng");
            user3.setPassword("qwer");
            user3.setIsActive(true);

            userRepository.saveAll(List.of(user, user2, user3));
        }
    }

    private void initCategories() {
        if (categoryRepository.count() == 0) {
            Category electronics = new Category();
            electronics.setName("Electronics");
            electronics.setIcon("💻");

            Category fashion = new Category();
            fashion.setName("Fashion");
            fashion.setIcon("👕");

            Category food = new Category();
            food.setName("Food");
            food.setIcon("🍔");

            Category books = new Category();
            books.setName("Books");
            books.setIcon("📚");

            Category sports = new Category();
            sports.setName("Sports");
            sports.setIcon("⚽");

            categoryRepository.saveAll(List.of(electronics, fashion, food, books, sports));
        }
    }
}