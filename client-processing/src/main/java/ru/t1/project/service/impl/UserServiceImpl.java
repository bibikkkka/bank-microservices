package ru.t1.project.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.t1.project.dto.UserDTO;
import ru.t1.project.model.User;
import ru.t1.project.repository.UserRepository;
import ru.t1.project.service.UserService;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }
}
