package rasf.taskmanagerprototype.application;

import org.springframework.stereotype.Service;
import rasf.taskmanagerprototype.application.output.TaskOutput;
import rasf.taskmanagerprototype.domain.TaskId;
import rasf.taskmanagerprototype.domain.TaskRepository;
import rasf.taskmanagerprototype.domain.TaskNotFoundException;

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
