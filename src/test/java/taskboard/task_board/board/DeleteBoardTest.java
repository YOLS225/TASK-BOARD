package taskboard.task_board.board;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.board.application.usecases.DeleteBoard;
import taskboard.task_board.board.domain.Board;
import taskboard.task_board.board.infrastructure.persistence.InMemoryBoardRepository;
import taskboard.task_board.core.domain.exceptions.NotFoundException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class DeleteBoardTest {

    private final BoardRepository boardRepository = new InMemoryBoardRepository();
    private final DeleteBoard useCase = new DeleteBoard(boardRepository);


    Board board = Board.builder()
            .id("123")
            .name("kipilo")
            .build();

    @BeforeEach
    void setUp() {
        boardRepository.clear();
        boardRepository.save(board);
    }

    @Test
    void shoulDeleteBoard() {
        useCase.execute(board.getId());
        assertThat(boardRepository.findById(board.getId()).isEmpty()).isTrue();
    }


    @Test
    void shouldThrowWhenBoardIsNotFound() {
        assertThatThrownBy(() -> useCase.execute("124"))
                .isInstanceOf(NotFoundException.class);
    }

}
