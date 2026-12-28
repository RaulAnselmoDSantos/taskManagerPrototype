package rasf.taskmanagerprototype.infrastructure.http.task.request;

import rasf.taskmanagerprototype.application.task.input.UpdateTaskInput;
import rasf.taskmanagerprototype.domain.task.TaskStatus;

import java.util.Optional;

public record UpdateTaskRequest(Optional<String> title,
                                Optional<String> description,
                                Optional<String> status) {
    public UpdateTaskInput toInput() {
        return new UpdateTaskInput(title, description, status.map(TaskStatus::valueOf));
    }
}