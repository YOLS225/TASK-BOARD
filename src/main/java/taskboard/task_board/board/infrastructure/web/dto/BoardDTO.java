package taskboard.task_board.board.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;

public record BoardDTO(
        @NotBlank String name
) {
}
