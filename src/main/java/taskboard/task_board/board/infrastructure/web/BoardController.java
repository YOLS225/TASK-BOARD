package taskboard.task_board.board.infrastructure.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import taskboard.task_board.board.application.usecases.CreateBoard;
import taskboard.task_board.board.application.usecases.DeleteBoard;
import taskboard.task_board.board.application.usecases.GetBoardById;
import taskboard.task_board.board.domain.Board;
import taskboard.task_board.board.infrastructure.web.dto.BoardDTO;
import taskboard.task_board.core.infrastructure.web.viewmodel.IdResponse;

@RestController
@Tag(name = "Board")
@RequestMapping("/boards")
@RequiredArgsConstructor
public class BoardController {

    private final CreateBoard createBoard;
    private final GetBoardById getBoardById;
    private final DeleteBoard deleteBoard;

    @PostMapping()
    @Operation(summary = "Board creation")
    @ResponseStatus(HttpStatus.CREATED)
    public IdResponse create(@Valid @RequestBody BoardDTO dto) {
        return createBoard.execute(dto.name());
    }

    @GetMapping("/{id}")
    @Operation(summary = "get Board information")
    @ResponseStatus(HttpStatus.OK)
    public Board getById(@Valid @PathVariable String id){
        return getBoardById.execute(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id){
        deleteBoard.execute(id);
    }

}
