package taskboard.task_board.board.application.ports;

import taskboard.task_board.board.domain.Board;

import java.util.Optional;

public interface BoardRepository {
    void save(Board board);
    Optional<Board> findById(String id);
    Optional<Board> findByName(String name);
    void delete(Board board);
    void clear();
}
