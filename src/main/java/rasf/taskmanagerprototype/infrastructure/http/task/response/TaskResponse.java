package rasf.taskmanagerprototype.infrastructure.task.http.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import rasf.taskmanagerprototype.application.task.output.TaskOutput;
@JsonInclude(JsonInclude.Include.NON_ABSENT)
public record TaskResponse(String id, String title, String description, String status) {
    public static TaskResponse from(TaskOutput output) {
        return new TaskResponse(
                output.id(),
                output.title(),
                output.description().orElse(null),
                output.Status()
        );
    }
}
