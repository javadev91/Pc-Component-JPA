package com.barisd._07_UserPcComponentProject.service;

import com.barisd._07_UserPcComponentProject.dto.UserPcCountDto;
import com.barisd._07_UserPcComponentProject.entity.User;
import com.barisd._07_UserPcComponentProject.enums.EComponentType;
import com.barisd._07_UserPcComponentProject.repository.UserRepository;

import java.util.List;
import java.util.Optional;

public class UserService  extends BaseService<User, Long> {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        super(userRepository);
        this.userRepository = userRepository;
    }

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }
    public List<User> findUsersByName(String name) {
        return userRepository.findByName(name);
    }

    public List<User> filterUsersByAddress(String address) {
        return userRepository.filterByAddress(address);
    }

    public List<User> filterUsersByAgeRange(int minAge, int maxAge) {
        return userRepository.filterByAgeRange(minAge, maxAge);
    }

    public List<UserPcCountDto> getUsersOrderedByPcCount() {
        return userRepository.findAllUsersOrderByPcCountDesc();
    }

    public List<User> findUsersByComponentType(EComponentType componentType) {
        return userRepository.findUsersByComponentType(componentType);
    }

    public List<UserPcCountDto> findAllUsersOrderByPcCountDesc() {
        return userRepository.findAllUsersOrderByPcCountDesc();
    }
}
