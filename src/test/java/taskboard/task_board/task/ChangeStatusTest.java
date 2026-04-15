package taskboard.task_board.task;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.board.domain.Board;
import taskboard.task_board.board.infrastructure.persistence.InMemoryBoardRepository;
import taskboard.task_board.core.domain.model.Status;
import taskboard.task_board.task.application.ports.TaskRepository;
import taskboard.task_board.task.application.usecases.ChangeStatus;
import taskboard.task_board.task.domain.Task;
import taskboard.task_board.task.infrastructure.persistence.InMemoryTaskRepository;

import static org.assertj.core.api.Assertions.assertThat;

public class ChangeStatusTest {
    private final TaskRepository taskRepository = new InMemoryTaskRepository();
    private final BoardRepository boardRepository = new InMemoryBoardRepository();


    private final ChangeStatus useCase = new ChangeStatus(taskRepository);


    Board board = Board.builder()
            .id("abc")
            .name("test_1")
            .build();

    Task task = Task.builder()
            .id("123")
            .title("kipilo")
            .status(Status.TODO)
            .boardId("abc")
            .build();
    @BeforeEach
    void setUp() {
        taskRepository.clear();
        boardRepository.save(board);
        taskRepository.save(task);
    }

    @Test
    void shouldChangeTaskStatus() {
        Task response = useCase.execute(task.getId(),Status.IN_PROGRESS);

        assertThat(response.getId()).isNotNull();
        assertThat(taskRepository.findById(response.getId())).isPresent();
        assertThat(taskRepository.findByTitle(task.getTitle())).isPresent();
        assertThat(taskRepository.findByStatus(Status.IN_PROGRESS)).isPresent();
    }

}
