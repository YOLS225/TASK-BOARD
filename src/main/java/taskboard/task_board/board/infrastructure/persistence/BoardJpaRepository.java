package taskboard.task_board.board.infrastructure.persistence;

import org.springframework.data.repository.CrudRepository;
import taskboard.task_board.board.domain.Board;

import java.util.Optional;

public interface BoardJpaRepository extends CrudRepository<Board,String> {
    Optional<Board> findByName(String name);
}
