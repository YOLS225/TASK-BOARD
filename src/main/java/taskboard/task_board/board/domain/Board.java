package taskboard.task_board.board.domain;

import jakarta.persistence.*;
import lombok.*;
import taskboard.task_board.task.domain.Task;

import java.util.ArrayList;
import java.util.List;


@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "boards")
public class Board {
    @Id
    @Column(name = "id", nullable = false)
    private String id;
    @Column(name = "name", nullable = false)
    private String name;

    @Builder.Default
    @OneToMany
//    @JoinColumn(name = "board_id")
    private List<Task> tasks = new ArrayList<>();

}
