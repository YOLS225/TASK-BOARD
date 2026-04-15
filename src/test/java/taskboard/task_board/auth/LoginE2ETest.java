package taskboard.task_board.auth;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import taskboard.task_board.auth.application.ports.PasswordHasher;
import taskboard.task_board.auth.application.ports.UserRepository;
import taskboard.task_board.auth.domain.User;
import taskboard.task_board.auth.infrastructure.web.dto.LoginDTO;
import taskboard.task_board.auth.infrastructure.web.viewmodel.LoginResponse;

import taskboard.task_board.IntegrationTest;

import static org.assertj.core.api.Assertions.assertThat;

class LoginE2ETest extends IntegrationTest {

    @Autowired
    private PasswordHasher passwordHasher;
    @Autowired
    private UserRepository userRepository;


    @BeforeEach
    void setUp() {
        userRepository.clear();
        var user = new User("123","contact@fan.fr",passwordHasher.hash("azerty"));
        userRepository.save(user);
    }

    @Test
    public void shouldLoginUser() throws Exception {

        var dto = new LoginDTO("contact@fan.fr","azerty");

        var result = mockMvc.perform(MockMvcRequestBuilders.post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();


        LoginResponse user = objectMapper.readValue(
                result.getResponse().getContentAsString(), LoginResponse.class);

        assertThat(user.token()).isNotNull();

    }

    @Test
    public void whenEmailIsInvalid_shouldThrow() throws Exception {

        var dto = new LoginDTO("not-contact@fan.fr","azerty");

        var result = mockMvc.perform(MockMvcRequestBuilders.post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(MockMvcResultMatchers.status().isUnauthorized());

    }

    @Test
    public void whenPasswordIsInvalid_shouldThrow() throws Exception {

        var dto = new LoginDTO("contact@fan.fr","not-azerty");

        var result = mockMvc.perform(MockMvcRequestBuilders.post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(MockMvcResultMatchers.status().isUnauthorized());

    }
}
