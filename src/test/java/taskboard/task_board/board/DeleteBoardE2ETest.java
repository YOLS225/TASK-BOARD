package taskboard.task_board.board;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import taskboard.task_board.IntegrationTest;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.board.domain.Board;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class DeleteBoardE2ETest extends IntegrationTest {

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
    void shouldDeleteBoard() throws Exception {
        mockMvc.perform(delete("/boards/" + baord.getId())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
    }

    @Test
    void shouldReturn404WhenBoardIsNotFound() throws Exception {
        mockMvc.perform(delete("/boards/id-inexistant")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNotFound());
    }

}