package taskboard.task_board.task.infrastructure.persistence;

import taskboard.task_board.core.domain.model.Status;
import taskboard.task_board.task.application.ports.TaskRepository;
import taskboard.task_board.task.domain.Task;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryTaskRepository implements TaskRepository {

    private final Map<String, Task> store = new HashMap<>();

    @Override
    public void save(Task task) {
        store.put(task.getId(), task);
    }

    @Override
    public Optional<Task> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Optional<Task> findByTitle(String title) {
        return store.values().stream()
                .filter(u -> u.getTitle().equals(title))
                .findFirst();
    }

    @Override
    public Optional<Task> findByStatus(Status status) {
        return store.values().stream()
                .filter(u -> u.getStatus().equals(status))
                .findFirst();
    }

    @Override
    public void delete(Task task) {
        store.remove(task.getId());
    }


    @Override
    public void clear() {
        store.clear();
    }
}
