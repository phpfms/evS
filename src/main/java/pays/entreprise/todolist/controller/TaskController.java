package pays.entreprise.todolist.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import pays.entreprise.todolist.entities.Task;
import pays.entreprise.todolist.service.TaskService;

@Controller
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    // Page d'accueil : liste des taches
    @GetMapping("/")
    public String home() {
        return "redirect:/tasks";
    }

    @GetMapping("/tasks")
    public String listTasks(
            @RequestParam(defaultValue = "") String q,
            Model model) {

        model.addAttribute("tasks", taskService.searchTasks(q));
        model.addAttribute("q", q);

        return "tasks";
    }

    // Ajouter une tache
    @GetMapping("/tasks/new")
    public String addForm(Model model) {
        model.addAttribute("task", new Task());
        return "add-task";
    }

    @PostMapping("/tasks")
    public String addTask(
            @Valid @ModelAttribute("task") Task task,
            BindingResult result) {

        if (result.hasErrors()) {
            return "add-task";
        }

        taskService.saveTask(task);

        return "redirect:/tasks";
    }

    // Modifier une tache
    @GetMapping("/tasks/{id}/edit")
    public String editForm(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("task", taskService.getTaskById(id));

        return "edit-task";
    }

    @PostMapping("/tasks/{id}")
    public String updateTask(
            @PathVariable Long id,
            @Valid @ModelAttribute("task") Task task,
            BindingResult result) {

        if (result.hasErrors()) {
            return "edit-task";
        }

        task.setId(id);
        taskService.saveTask(task);

        return "redirect:/tasks";
    }

    // Supprimer une tache
    @PostMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable Long id) {

        taskService.deleteTask(id);

        return "redirect:/tasks";
    }
}
