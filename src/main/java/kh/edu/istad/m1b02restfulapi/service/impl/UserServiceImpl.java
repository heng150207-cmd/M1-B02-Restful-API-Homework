package kh.edu.istad.m1b02restfulapi.service.impl;

import kh.edu.istad.m1b02restfulapi.dto.UserCreateRequest;
import kh.edu.istad.m1b02restfulapi.dto.UserRespone;
import kh.edu.istad.m1b02restfulapi.model.User;
import kh.edu.istad.m1b02restfulapi.repository.UserRepository;
import kh.edu.istad.m1b02restfulapi.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public UserRespone create(UserCreateRequest userCreateRequest){
        //1,Maping data from dto domain model
        User user = new User();
        user.setUsername(userCreateRequest.username());
        user.setPassword(userCreateRequest.password());
        user.setFullName(userCreateRequest.fullname());
        //2.manage system data
        user.setIsActive(true);

        // 3. Save data
        User savedUser = userRepository.save(user);
        log.info("After saving user: {}", user.getId());

        // 4. Map data from domain model to dto
        return UserRespone.builder()
                .id(savedUser.getId())
                .fullName(savedUser.getFullName())
                .isActive(savedUser.getIsActive())
                .build();

    }

    @Override
    public void deleteById(UUID id) {

    }

    @Override
    public List<UserRespone> getAll() {
        return userRepository.findAll()
                .stream()
                .map(user -> UserRespone.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .isActive(user.getIsActive())
                .build())
        .toList();
    }

    @Override
    public UserRespone getById(UUID id) {
            return userRepository.findById(id)
                    .map(user -> UserRespone.builder()
                            .id(user.getId())
                            .fullName(user.getFullName())
                            .isActive(user.getIsActive())
                            .build())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "User not found"));
    }
}
