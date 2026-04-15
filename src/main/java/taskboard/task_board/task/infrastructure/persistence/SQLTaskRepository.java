package taskboard.task_board.task.infrastructure.persistence;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.board.domain.Board;
import taskboard.task_board.board.infrastructure.persistence.BoardJpaRepository;
import taskboard.task_board.core.domain.model.Status;
import taskboard.task_board.task.application.ports.TaskRepository;
import taskboard.task_board.task.domain.Task;

import java.util.Optional;

@Repository
@Primary
public class SQLTaskRepository implements TaskRepository {

    private final TaskJpaRepository jpa;

    public SQLTaskRepository(TaskJpaRepository jpa){
        this.jpa = jpa;
    }


    @Override
    public void save(Task task) {
        jpa.save(task);
    }

    @Override
    public Optional<Task> findById(String id) {
        return jpa.findById(id);
    }

    @Override
    public Optional<Task> findByTitle(String title) {
        return jpa.findByTitle(title);
    }

    @Override
    public Optional<Task> findByStatus(Status status) {
        return jpa.findByStatus(status);
    }

    @Override
    public void delete(Task task) {
        jpa.delete(task);
    }

    @Override
    public void clear() {
        jpa.deleteAll();
    }
}
