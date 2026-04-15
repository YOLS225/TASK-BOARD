package taskboard.task_board.board;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import taskboard.task_board.board.application.ports.BoardRepository;

import taskboard.task_board.board.application.usecases.GetBoardById;
import taskboard.task_board.board.domain.Board;
import taskboard.task_board.board.infrastructure.persistence.InMemoryBoardRepository;

import taskboard.task_board.core.domain.exceptions.NotFoundException;



import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class GetBoardByIdTest {
    private final BoardRepository boardRepository = new InMemoryBoardRepository();
    private final GetBoardById useCase = new GetBoardById(boardRepository);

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
    void shouldGetBoard() {
        var response = useCase.execute("123");

        assertThat(response).isNotNull();
        assertThat(boardRepository.findById(response.getId())).isPresent();
        assertThat(boardRepository.findByName(response.getName())).isPresent();
    }


    @Test
    void shouldThrowWhenBordIsNotFound() {
        assertThatThrownBy(() -> useCase.execute("124"))
                .isInstanceOf(NotFoundException.class);
    }

}
