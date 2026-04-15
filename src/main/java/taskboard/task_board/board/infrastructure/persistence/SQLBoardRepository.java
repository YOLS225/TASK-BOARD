package taskboard.task_board.board.infrastructure.persistence;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.board.domain.Board;

import java.util.Optional;

@Repository
@Primary
public class SQLBoardRepository implements BoardRepository {

    private final BoardJpaRepository jpa;

    public SQLBoardRepository(BoardJpaRepository jpa){
        this.jpa = jpa;
    }

    @Override
    public void save(Board board) {
        jpa.save(board);
    }

    @Override
    public Optional<Board> findById(String id) {
        return jpa.findById(id);
    }

    @Override
    public Optional<Board> findByName(String name) {
        return jpa.findByName(name);
    }

    @Override
    public void delete(Board board) {
        jpa.delete(board);

    }

    @Override
    public void clear() {
        jpa.deleteAll();
    }
}
