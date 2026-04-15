package taskboard.task_board.task.infrastructure.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import taskboard.task_board.core.infrastructure.web.viewmodel.IdResponse;
import taskboard.task_board.task.application.usecases.ChangeStatus;
import taskboard.task_board.task.application.usecases.CreateTask;
import taskboard.task_board.task.domain.Task;
import taskboard.task_board.task.infrastructure.web.dto.ChangeStatusDTO;
import taskboard.task_board.task.infrastructure.web.dto.TaskDTO;

@RestController
@Tag(name = "Task")
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final CreateTask createTask;
    private final ChangeStatus changeStatus;

    @PostMapping("/{boardId}")
    @Operation(summary = "Task creation")
    @ResponseStatus(HttpStatus.CREATED)
    public IdResponse create(
            @PathVariable String boardId,
            @Valid @RequestBody TaskDTO dto
    ) {
        return createTask.execute(boardId,dto.title());
    }


    @PatchMapping("/{id}")
    @Operation(summary = "Change Task status")
    @ResponseStatus(HttpStatus.OK)
    public Task changeStatus(
            @PathVariable String id,
            @Valid @RequestBody ChangeStatusDTO dto
    ) {
        return changeStatus.execute(id,dto.status());
    }


}
