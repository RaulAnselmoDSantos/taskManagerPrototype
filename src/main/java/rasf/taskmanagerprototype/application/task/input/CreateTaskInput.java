package rasf.taskmanagerprototype.application.task.input;

import java.util.Optional;

public record CreateTaskInput(String title, Optional<String> description) {

}
