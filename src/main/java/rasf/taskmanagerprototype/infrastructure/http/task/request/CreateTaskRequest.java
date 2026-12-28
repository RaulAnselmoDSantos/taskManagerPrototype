package rasf.taskmanagerprototype.infrastructure.task.http.request;

import rasf.taskmanagerprototype.application.task.input.CreateTaskInput;

import java.util.Optional;

public record CreateTaskRequest(String title, Optional<String> description) {
    public CreateTaskInput toInput() {
        return new CreateTaskInput(title, description);
    }
}
