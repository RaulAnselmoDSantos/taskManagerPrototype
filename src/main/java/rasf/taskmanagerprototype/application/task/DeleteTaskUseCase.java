package rasf.taskmanagerprototype.application.task;

import org.springframework.stereotype.Service;
import rasf.taskmanagerprototype.domain.task.TaskId;
import rasf.taskmanagerprototype.domain.task.TaskNotFoundException;
import rasf.taskmanagerprototype.domain.task.TaskRepository;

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
