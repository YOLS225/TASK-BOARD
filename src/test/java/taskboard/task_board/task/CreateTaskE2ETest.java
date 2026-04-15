package taskboard.task_board.task;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import taskboard.task_board.IntegrationTest;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.board.domain.Board;
import taskboard.task_board.board.infrastructure.web.dto.BoardDTO;
import taskboard.task_board.core.domain.model.Status;
import taskboard.task_board.task.application.ports.TaskRepository;
import taskboard.task_board.task.domain.Task;
import taskboard.task_board.task.infrastructure.web.dto.TaskDTO;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class CreateTaskE2ETest extends IntegrationTest {

    @Autowired
    private BoardRepository boardRepository;

    @Autowired
    private TaskRepository taskRepository;

    private String token;

    Board board = Board.builder()
            .id("123")
            .name("kipilo")
            .build();


    @BeforeEach
    void setUp() throws Exception {
        boardRepository.clear();
        taskRepository.clear();
        boardRepository.save(board);
        token = getToken("test@board.fr", "password123");
    }

    @Test
    void shouldCreateTask() throws Exception {
        var dto = new TaskDTO("task_1");

        mockMvc.perform(post("/tasks/"+board.getId())
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty());
    }

    @Test
    void shouldReturn404WhenTaskIsNotFound() throws Exception {
        var dto = new TaskDTO("task_1");
        mockMvc.perform(post("/tasks/id-inexistant")
                        .header("Authorization", "Bearer " + token)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto))
                )
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturn409WhenTitleAlreadyUsed() throws Exception {
        var dto = new TaskDTO("task_1");

        mockMvc.perform(post("/tasks/"+board.getId())
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/tasks/"+board.getId())
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isConflict());
    }
}