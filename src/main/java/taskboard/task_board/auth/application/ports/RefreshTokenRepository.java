package taskboard.task_board.auth.application.ports;


import taskboard.task_board.auth.domain.RefreshToken;

import java.util.Optional;

public interface RefreshTokenRepository {
    void save(RefreshToken token);
    Optional<RefreshToken> findByToken(String token);
    void deleteByToken(String token);
    void clear();
}
