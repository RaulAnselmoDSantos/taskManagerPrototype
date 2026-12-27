package rasf.taskmanagerprototype.application;

import org.springframework.stereotype.Service;
import rasf.taskmanagerprototype.application.input.CreateTaskInput;
import rasf.taskmanagerprototype.application.output.TaskOutput;
import rasf.taskmanagerprototype.domain.Task;
import rasf.taskmanagerprototype.domain.TaskRepository;

@Service
public class CreateTaskUseCase {
    //Dependencia que precisamos
    private final TaskRepository repository;

    //Indico no construtor quais dependencias usar.
    public CreateTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutput execute(CreateTaskInput input) {
        var task = new Task(input.title(), input.description());
        var saved = repository.save(task);

        return TaskOutput.from(saved);
    }
}
