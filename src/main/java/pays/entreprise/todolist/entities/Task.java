package pays.entreprise.todolist.entities;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
/*
 * Classe qui représente une tâche
 * */
@Entity
@Table(name = "task")
@Getter
@Setter
@NoArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom est obligatoire")
    private String name;

    @NotNull(message = "La date est obligatoire")
    @Column(name = "task_date")
    private LocalDate date;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String category;
}
