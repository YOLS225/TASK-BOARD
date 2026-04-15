package taskboard.task_board.task;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.board.domain.Board;
import taskboard.task_board.board.infrastructure.persistence.InMemoryBoardRepository;
import taskboard.task_board.core.domain.exceptions.ConflictException;
import taskboard.task_board.core.domain.model.Status;
import taskboard.task_board.task.application.ports.TaskRepository;
import taskboard.task_board.task.application.usecases.CreateTask;
import taskboard.task_board.task.infrastructure.persistence.InMemoryTaskRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CreateTaskTest {
    private final TaskRepository taskRepository = new InMemoryTaskRepository();
    private final BoardRepository boardRepository = new InMemoryBoardRepository();

    private final CreateTask useCase = new CreateTask(taskRepository,boardRepository);

    Board board = Board.builder()
            .id("kipilo")
            .name("kipilo")
            .build();

    @BeforeEach
    void setUp() {
        taskRepository.clear();
        boardRepository.save(board);
    }

    @Test
    void shouldCreateTask() {
        var response = useCase.execute(board.getId(),"task_1");

        assertThat(response.id()).isNotNull();
        assertThat(taskRepository.findById(response.id())).isPresent();
        assertThat(taskRepository.findByTitle("task_1")).isPresent();
        assertThat(taskRepository.findByStatus(Status.TODO)).isPresent();
    }


    @Test
    void shouldThrowWhenTitleAlreadyUsed() {
        useCase.execute(board.getId(),"task_1");

        assertThatThrownBy(() -> useCase.execute(board.getId(),"task_1"))
                .isInstanceOf(ConflictException.class);
    }

}
