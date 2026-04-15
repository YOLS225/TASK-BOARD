package taskboard.task_board.auth.infrastructure.persistence;


import org.springframework.data.repository.CrudRepository;
import taskboard.task_board.auth.domain.RefreshToken;

interface RefreshTokenJpaRepository extends CrudRepository<RefreshToken, String> {
}
