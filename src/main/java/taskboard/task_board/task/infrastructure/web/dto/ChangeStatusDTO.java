package taskboard.task_board.task.infrastructure.web.dto;

import taskboard.task_board.core.domain.model.Status;

public record ChangeStatusDTO(
        Status status
) {
}
