package taskboard.task_board.task.application.usecases;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import taskboard.task_board.core.domain.exceptions.ConflictException;
import taskboard.task_board.core.domain.exceptions.NotFoundException;
import taskboard.task_board.core.domain.model.Status;
import taskboard.task_board.task.application.ports.TaskRepository;
import taskboard.task_board.task.domain.Task;

@Service
@RequiredArgsConstructor
public class ChangeStatus {
    private final TaskRepository taskRepository;

    public Task execute(String id, Status status){

        Task task = taskRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Task"));

        Status actualStatus = task.getStatus();

        boolean isValid = (actualStatus == Status.TODO && status == Status.IN_PROGRESS) ||
                          (actualStatus == Status.IN_PROGRESS && status == Status.DONE);

        if (!isValid) {
            throw new ConflictException("Vous ne pouvez pas effectuer cette action !");
        }

        task.setStatus(status);
        taskRepository.save(task);

        return task;
    }
}
