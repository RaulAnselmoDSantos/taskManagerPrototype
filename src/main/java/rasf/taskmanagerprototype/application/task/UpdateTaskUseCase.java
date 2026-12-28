package rasf.taskmanagerprototype.application.task;

import org.springframework.stereotype.Service;
import rasf.taskmanagerprototype.application.task.input.UpdateTaskInput;
import rasf.taskmanagerprototype.application.task.output.TaskOutput;
import rasf.taskmanagerprototype.domain.task.TaskId;
import rasf.taskmanagerprototype.domain.task.TaskNotFoundException;
import rasf.taskmanagerprototype.domain.task.TaskRepository;

@Service
public class UpdateTaskUseCase {
    private final TaskRepository repository;

    public UpdateTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutput execute(TaskId id, UpdateTaskInput input) {
        var task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        task.update(input.title(), input.description(), input.status());
        var updated = repository.save(task);
        return TaskOutput.from(updated);
    }
}