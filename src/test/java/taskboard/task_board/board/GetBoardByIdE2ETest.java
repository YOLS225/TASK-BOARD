package taskboard.task_board.board;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import taskboard.task_board.IntegrationTest;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.board.domain.Board;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class GetBoardByIdE2ETest extends IntegrationTest {

    @Autowired
    private BoardRepository boardRepository;

    Board baord = Board.builder()
            .id("123")
            .name("kipilo")
            .build();

    private String token;

    @BeforeEach
    void setUp() throws Exception {
        boardRepository.clear();
        boardRepository.save(baord);
        token = getToken("test@board.fr", "password123");
    }

    @Test
    void shouldGetBoard() throws Exception {
        mockMvc.perform(get("/boards/" + baord.getId())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("123"))
                .andExpect(jsonPath("$.name").value("kipilo"));
    }

    @Test
    void shouldReturn404WhenBoardIsNotFound() throws Exception {
        mockMvc.perform(get("/boards/id-inexistant")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNotFound());
    }

}