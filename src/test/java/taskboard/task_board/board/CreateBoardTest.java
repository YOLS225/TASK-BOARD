package taskboard.task_board.board;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.board.application.usecases.CreateBoard;
import taskboard.task_board.board.infrastructure.persistence.InMemoryBoardRepository;
import taskboard.task_board.core.domain.exceptions.ConflictException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CreateBoardTest {
    private final BoardRepository boardRepository = new InMemoryBoardRepository();
    private final CreateBoard useCase = new CreateBoard(boardRepository);

    @BeforeEach
    void setUp() {
        boardRepository.clear();
    }

    @Test
    void shouldCreateBoard() {
        var response = useCase.execute("board_test");

        assertThat(response.id()).isNotNull();
        assertThat(boardRepository.findById(response.id())).isPresent();
        assertThat(boardRepository.findByName("board_test")).isPresent();
    }


    @Test
    void shouldThrowWhenNameAlreadyUsed() {
        useCase.execute("board_test");

        assertThatThrownBy(() -> useCase.execute("board_test"))
                .isInstanceOf(ConflictException.class);
    }
}
