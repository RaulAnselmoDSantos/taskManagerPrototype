package rasf.taskmanagerprototype.application.task;

import org.springframework.stereotype.Service;
import rasf.taskmanagerprototype.application.task.output.TaskOutput;
import rasf.taskmanagerprototype.domain.task.TaskId;
import rasf.taskmanagerprototype.domain.task.TaskRepository;
import rasf.taskmanagerprototype.domain.task.TaskNotFoundException;

@Service
public class GetTaskByIdUseCase {
    private final TaskRepository repository;

    public GetTaskByIdUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutput execute(TaskId id) {
        return repository.findById(id).map(TaskOutput::from).orElseThrow(() -> new TaskNotFoundException(id));
    }
}
