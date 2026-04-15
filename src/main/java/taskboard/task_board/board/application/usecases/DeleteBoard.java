package taskboard.task_board.board.application.usecases;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.core.domain.exceptions.ConflictException;
import taskboard.task_board.core.domain.exceptions.NotFoundException;
import taskboard.task_board.core.domain.model.Status;

@Service
@RequiredArgsConstructor
public class DeleteBoard {
    private final BoardRepository boardRepository;

    public void execute (String id){
        var board = boardRepository.findById(id).orElseThrow(
                ()-> new NotFoundException("Board"));

        boolean hasInProgress = board.getTasks().stream()
                .anyMatch(task -> Status.IN_PROGRESS.equals(task.getStatus()));

        if (hasInProgress){
            throw new ConflictException("vous ne pouvez pas supprimer ce tableau !");
        }
        boardRepository.delete(board);
    }
}
