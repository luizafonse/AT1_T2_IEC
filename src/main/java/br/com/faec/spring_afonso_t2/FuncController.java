package br.com.faec.spring_afonso_t2;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
public class FuncController {
    
    private List<Func> tasks = new ArrayList<>();
    private Long nextId = 1L;
    
    //1 todas as tarefas
    @GetMapping
    public List<Func> getAllTasks() {
        return tasks;
    }
    
    //2 nova tarefa
    @PostMapping
    public Func createTask(@RequestBody Func task) {
        task.setId(nextId++);
        tasks.add(task);
        return task;
    }
    
    // 3 tarefa por id
    @GetMapping("/{id}")
    public Func getTaskById(@PathVariable Long id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}