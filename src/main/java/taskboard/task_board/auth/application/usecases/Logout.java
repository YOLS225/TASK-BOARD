package taskboard.task_board.auth.application.usecases;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import taskboard.task_board.auth.application.ports.RefreshTokenRepository;

@Service
@RequiredArgsConstructor
public class Logout {

    private final RefreshTokenRepository refreshTokenRepository;

    public void execute(String refreshToken) {
        refreshTokenRepository.deleteByToken(refreshToken);
    }
}
