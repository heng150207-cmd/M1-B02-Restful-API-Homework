package kh.edu.istad.m1b02restfulapi.service.impl;

import kh.edu.istad.m1b02restfulapi.dto.UserCreateRequest;
import kh.edu.istad.m1b02restfulapi.dto.UserRespone;
import kh.edu.istad.m1b02restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.m1b02restfulapi.mapper.UserMapper;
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
    private final UserMapper userMapper;

    @Override
    public UserRespone create(UserCreateRequest userCreateRequest){
//        if(userRepository.existsByUsername(userCreateRequest.username())){
//            throw  new ResponseStatusException(
//                    HttpStatus.CONFLICT,
//                    "Use already exists"
//            );
//        }
        userRepository.findByUsername(userCreateRequest.username())
                .ifPresent(user -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT,
                            "Username already exists");
                });

        User user = userMapper.mapUserCreateRequestToUser(userCreateRequest);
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
    public UserRespone updateById(UUID id, UserUpdateRequest userUpdateRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
        log.info("Before maping:{}", user);
        userMapper.mapUserUpdateRequestToUser(userUpdateRequest, user);
        log.info("After mapping: {}", user.getFullName());
        userRepository.save(user);
        return userMapper.mapUserToUserRespone(user);
    }


    @Override
    public void deleteById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "User not found"));
        userRepository.deleteById(id);
    }

    @Override
    public List<UserRespone> getAll() {
        return userRepository.findAll()
                .stream()
                .map( userMapper::mapUserToUserRespone)
        .toList();
    }

    @Override
    public UserRespone getById(UUID id) {
            return userRepository.findById(id)
                    .map(userMapper::mapUserToUserRespone)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "User not found"));
    }


}
