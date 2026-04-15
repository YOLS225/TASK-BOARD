package taskboard.task_board.task.domain;

import jakarta.persistence.*;
import lombok.*;
import taskboard.task_board.board.domain.Board;
import taskboard.task_board.core.domain.model.Status;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @Column(name = "id", nullable = false)
    private String id;
    @Column(name = "title", nullable = false)
    private String title;
    @Column(name = "status", nullable = false)
    private Status status;
    @Column(name = "board_id", nullable = false)
    private String boardId;
//    @OneToMany
//    private Board board;


}
