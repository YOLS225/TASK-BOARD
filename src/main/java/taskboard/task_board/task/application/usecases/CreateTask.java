package taskboard.task_board.task.application.usecases;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.core.domain.exceptions.ConflictException;
import taskboard.task_board.core.domain.exceptions.NotFoundException;
import taskboard.task_board.core.domain.model.Status;
import taskboard.task_board.core.infrastructure.web.viewmodel.IdResponse;
import taskboard.task_board.task.application.ports.TaskRepository;
import taskboard.task_board.task.domain.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CreateTask {
    private final TaskRepository taskRepository;
    private final BoardRepository boardRepository;

    public IdResponse execute(String boardId,String title){

        var board = boardRepository.findById(boardId).orElseThrow(
                ()-> new NotFoundException("Board"));

        taskRepository.findByTitle(title).ifPresent(_ -> {
            throw new ConflictException("Le titre saisi est déjà utilisé !");
        });

        Task task = Task.builder()
                .id(UUID.randomUUID().toString())
                .title(title)
                .boardId(boardId)
                .status(Status.TODO)
                .build();

        taskRepository.save(task);

        if (board.getTasks() == null) {
            board.setTasks(new ArrayList<>());
        }
        board.getTasks().add(task);

        boardRepository.save(board);


        return new IdResponse(task.getId());
    }


}
