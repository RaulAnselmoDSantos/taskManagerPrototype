package rasf.taskmanagerprototype.application.input;

import rasf.taskmanagerprototype.domain.TaskStatus;

import java.util.Optional;

public record UpdateTaskInput(Optional<String> title,
                              Optional<String> description,
                              Optional<TaskStatus> status) {
}
