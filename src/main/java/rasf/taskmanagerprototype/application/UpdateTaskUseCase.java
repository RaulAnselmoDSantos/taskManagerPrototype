package rasf.taskmanagerprototype.application;

import rasf.taskmanagerprototype.application.input.UpdateTaskInput;
import rasf.taskmanagerprototype.application.output.TaskOutput;
import rasf.taskmanagerprototype.domain.TaskId;
import rasf.taskmanagerprototype.domain.TaskNotFoundException;
import rasf.taskmanagerprototype.domain.TaskRepository;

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