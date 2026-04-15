package taskboard.task_board.board.application.usecases;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.board.domain.Board;

import taskboard.task_board.core.domain.exceptions.ConflictException;
import taskboard.task_board.core.infrastructure.web.viewmodel.IdResponse;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CreateBoard {
    private final BoardRepository boardRepository;

    public IdResponse execute (String name){

        boardRepository.findByName(name).ifPresent(_ -> {
            throw new ConflictException("Le nom saisi est déjà utilisé !");
        });

        Board board = Board.builder()
                .id(UUID.randomUUID().toString())
                .name(name)
                .build();

        boardRepository.save(board);

        return new IdResponse(board.getId());
    }
}
