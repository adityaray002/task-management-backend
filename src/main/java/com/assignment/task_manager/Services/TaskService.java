package com.assignment.task_manager.Services;

import com.assignment.task_manager.Entities.Task;
import com.assignment.task_manager.Enums.Priority;
import com.assignment.task_manager.Enums.TaskStatus;
import com.assignment.task_manager.Repositories.TaskRepository;
import com.assignment.task_manager.Repositories.UserRepository;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;



@Service
public class TaskService {

    private final TaskRepository repo;
    private final UserRepository userRepo;

    public TaskService(TaskRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    public Task create(Task task) {
        return repo.save(task);
    }

    public Page<Task> list(TaskStatus status, Priority priority, Pageable pageable) {
        return repo.findAll((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (status != null) predicates.add(cb.equal(root.get("status"), status));
            if (priority != null) predicates.add(cb.equal(root.get("priority"), priority));
            return cb.and(predicates.toArray(new Predicate[0]));
        }, pageable);
    }

    public Task get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
    }

    public Task update(Long id, Task task) {
        Task existing = get(id);
        existing.setTitle(task.getTitle());
        existing.setDescription(task.getDescription());
        existing.setPriority(task.getPriority());
        existing.setStatus(task.getStatus());
        existing.setDueDate(task.getDueDate());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.delete(get(id));
    }
}

