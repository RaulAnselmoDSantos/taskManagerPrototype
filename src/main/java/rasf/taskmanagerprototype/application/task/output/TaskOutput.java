package rasf.taskmanagerprototype.application.task.output;

import rasf.taskmanagerprototype.domain.task.Task;

import java.util.Optional;

public record TaskOutput(String id, String title, Optional<String> description, String Status) {
    public static TaskOutput from(Task task) {
        return new TaskOutput(task.getId().id().toString(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus().name());
    }
}
