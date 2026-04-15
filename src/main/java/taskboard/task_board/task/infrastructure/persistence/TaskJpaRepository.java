package taskboard.task_board.task.infrastructure.persistence;

import org.springframework.data.repository.CrudRepository;
import taskboard.task_board.board.domain.Board;
import taskboard.task_board.core.domain.model.Status;
import taskboard.task_board.task.domain.Task;

import java.util.Optional;

public interface TaskJpaRepository extends CrudRepository<Task,String> {
    Optional<Task> findByTitle(String title);
    Optional<Task> findByStatus (Status status);
}
