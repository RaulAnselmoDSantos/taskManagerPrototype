package rasf.taskmanagerprototype.application;

import org.springframework.stereotype.Service;
import rasf.taskmanagerprototype.domain.TaskId;
import rasf.taskmanagerprototype.domain.TaskNotFoundException;
import rasf.taskmanagerprototype.domain.TaskRepository;

@Service
public class DeleteTaskUseCase {
    private final TaskRepository repository;

    public DeleteTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public void execute(TaskId taskId) {
        if(repository.findById(taskId).isEmpty()) {
            throw new TaskNotFoundException(taskId);
        }
        repository.delete(taskId);
    }
}
