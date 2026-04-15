package taskboard.task_board.auth.infrastructure.persistence;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Component;
import taskboard.task_board.auth.application.ports.PasswordHasher;

@Component
public class BcryptPasswordHasher implements PasswordHasher {

    @Override
    public String hash(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(10));
    }

    @Override
    public boolean match(String plainPassword, String hashedPassword) {
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}