package com.worksuite.service;
import com.worksuite.entity.Task;
import com.worksuite.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class TaskService {
    private final TaskRepository repo;
    public TaskService(TaskRepository repo){ this.repo = repo; }
    public List<Task> findAll(){ return repo.findAll(); }
    public Optional<Task> findById(Long id){ return repo.findById(id); }
    public Task create(Task t){ return repo.save(t); }
    public void delete(Long id){ repo.deleteById(id); }
}
