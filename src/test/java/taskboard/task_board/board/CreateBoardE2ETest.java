package taskboard.task_board.board;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import taskboard.task_board.IntegrationTest;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.board.infrastructure.web.dto.BoardDTO;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class CreateBoardE2ETest extends IntegrationTest {

    @Autowired
    private BoardRepository boardRepository;

    private String token;

    @BeforeEach
    void setUp() throws Exception {
        boardRepository.clear();
        token = getToken("test@board.fr", "password123");
    }

    @Test
    void shouldCreateBoard() throws Exception {
        var dto = new BoardDTO("kipilo");

        mockMvc.perform(post("/boards")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty());
    }

    @Test
    void shouldReturn409WhenNameAlreadyUsed() throws Exception {
        var dto = new BoardDTO("kipilo");

        mockMvc.perform(post("/boards")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/boards")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isConflict());
    }
}