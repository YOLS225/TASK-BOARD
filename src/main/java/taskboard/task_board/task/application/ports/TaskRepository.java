package taskboard.task_board.task.application.ports;


import taskboard.task_board.core.domain.model.Status;
import taskboard.task_board.task.domain.Task;

import java.util.Optional;

public interface TaskRepository {
    void save(Task task);
    Optional<Task> findById(String id);
    Optional<Task> findByTitle(String title);
    Optional<Task> findByStatus(Status status);
    void delete(Task task);
    void clear();
}
