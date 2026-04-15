package taskboard.task_board.auth.infrastructure.web.viewmodel;

public record LoginResponse(String token, String refreshToken, String message) {}
