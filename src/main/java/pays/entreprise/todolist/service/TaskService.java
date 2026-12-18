package pays.entreprise.todolist.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import pays.entreprise.todolist.dao.TaskRepository;
import pays.entreprise.todolist.entities.Task;

/*
 * Classe qui contient la logique métier
 * */
@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public List<Task> getAllTasks() {
        return taskRepository.findAllByOrderByDateAsc();
    }

    public List<Task> searchTasks(String name) {
        if (name == null || name.isBlank()) {
            return getAllTasks();
        }

        return taskRepository
                .findByNameContainingIgnoreCaseOrderByDateAsc(name);
    }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException("Tache introuvable"));
    }

    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
