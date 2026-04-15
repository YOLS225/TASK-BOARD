package taskboard.task_board.board.infrastructure.persistence;

import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.board.domain.Board;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryBoardRepository implements BoardRepository {

    private final Map<String, Board> store = new HashMap<>();
    @Override
    public void save(Board board) {
        store.put(board.getId(), board);
    }

    @Override
    public Optional<Board> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Optional<Board> findByName(String name) {
        return store.values().stream()
                .filter(u -> u.getName().equals(name))
                .findFirst();
    }

    @Override
    public void delete(Board board) {
        store.remove(board.getId());
    }

    @Override
    public void clear() {
        store.clear();
    }
}
