package taskboard.task_board.board.application.usecases;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import taskboard.task_board.board.application.ports.BoardRepository;
import taskboard.task_board.board.domain.Board;
import taskboard.task_board.core.domain.exceptions.NotFoundException;

@Service
@RequiredArgsConstructor
public class GetBoardById {
    private final BoardRepository boardRepository;

    public Board execute (String id){
        return boardRepository.findById(id).orElseThrow(
                ()-> new NotFoundException("Board"));
    }

}


