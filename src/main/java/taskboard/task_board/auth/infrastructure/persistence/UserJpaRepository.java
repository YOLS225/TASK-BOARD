package taskboard.task_board.auth.infrastructure.persistence;

import org.springframework.data.repository.CrudRepository;
import taskboard.task_board.auth.domain.User;

import java.util.Optional;

interface UserJpaRepository extends CrudRepository<User, String> {
    Optional<User> findByEmail(String email);
}
