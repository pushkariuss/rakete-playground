package ru.pushkariuss.rakete.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.pushkariuss.rakete.repository.UsersRepository;

@Service
@RequiredArgsConstructor
public class UsersService {
    private final UsersRepository usersRepository;

    public boolean userExists(Long userId) {
        return usersRepository.findById(userId).isPresent();
    }
}
