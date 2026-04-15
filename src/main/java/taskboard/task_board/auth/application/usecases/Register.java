package taskboard.task_board.auth.application.usecases;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import taskboard.task_board.auth.application.ports.PasswordHasher;
import taskboard.task_board.auth.application.ports.UserRepository;
import taskboard.task_board.auth.domain.User;
import taskboard.task_board.core.domain.exceptions.ConflictException;
import taskboard.task_board.core.infrastructure.web.viewmodel.IdResponse;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class Register {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;

    public IdResponse execute(String email, String password) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new ConflictException("Email déjà utilisé");
        }

        var user = new User(
                UUID.randomUUID().toString(),
                email,
                passwordHasher.hash(password)
        );

        userRepository.save(user);
        return new IdResponse(user.getId());
    }
}