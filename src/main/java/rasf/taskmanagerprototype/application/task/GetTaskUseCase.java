package rasf.taskmanagerprototype.application.task;

import org.springframework.stereotype.Service;
import rasf.taskmanagerprototype.application.task.output.TaskOutput;
import rasf.taskmanagerprototype.domain.task.TaskRepository;

import java.util.List;

@Service
public class GetTaskUseCase {

    private final TaskRepository repository;

    public GetTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public List<TaskOutput> execute(){
        return repository.findAll().stream().map(TaskOutput::from).toList();
    }
}
