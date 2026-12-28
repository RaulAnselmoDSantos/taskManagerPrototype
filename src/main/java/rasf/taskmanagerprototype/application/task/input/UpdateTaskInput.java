package rasf.taskmanagerprototype.application.task.input;

import rasf.taskmanagerprototype.domain.task.TaskStatus;

import java.util.Optional;

public record UpdateTaskInput(Optional<String> title,
                              Optional<String> description,
                              Optional<TaskStatus> status) {
}
