package rasf.taskmanagerprototype.infrastructure.http.task.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import rasf.taskmanagerprototype.application.task.input.CreateTaskInput;

import java.util.Optional;

public record CreateTaskRequest(
        @NotNull
        @Size(min = 3, max = 100)
        String title,
        Optional<@Size(max = 250) String> description) {
    public CreateTaskInput toInput() {
        return new CreateTaskInput(title, description);
    }
}
