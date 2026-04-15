package taskboard.task_board.task;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import taskboard.task_board.IntegrationTest;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.board.domain.Board;
import taskboard.task_board.core.domain.model.Status;
import taskboard.task_board.task.application.ports.TaskRepository;
import taskboard.task_board.task.domain.Task;
import taskboard.task_board.task.infrastructure.web.dto.ChangeStatusDTO;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ChangeTaskStatusE2ETest extends IntegrationTest {
    
    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private BoardRepository boardRepository;

    private String token;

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
    void setUp() throws Exception {
        taskRepository.clear();
        boardRepository.save(board);
        taskRepository.save(task);
        token = getToken("test@board.fr", "password123");
    }

    @Test
    void shouldChangeTaskStatus() throws Exception {
        var dto = new ChangeStatusDTO(Status.IN_PROGRESS);

        mockMvc.perform(patch("/tasks/"+task.getId())
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNotEmpty());

        mockMvc.perform(patch("/tasks/"+task.getId())
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isConflict());
    }

    @Test
    void shouldReturn404WhenTaskIsNotFound() throws Exception {
        var dto = new ChangeStatusDTO(Status.IN_PROGRESS);
        mockMvc.perform(patch("/tasks/id-inexistant")
                        .header("Authorization", "Bearer " + token)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto))
                )
                .andExpect(status().isNotFound());
    }
    
}