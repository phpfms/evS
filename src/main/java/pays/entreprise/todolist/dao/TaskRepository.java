package pays.entreprise.todolist.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pays.entreprise.todolist.entities.Task;
/*
 * Interface qui communique avec la base de données
 * */
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findAllByOrderByDateAsc();

    List<Task> findByNameContainingIgnoreCaseOrderByDateAsc(String name);
}
