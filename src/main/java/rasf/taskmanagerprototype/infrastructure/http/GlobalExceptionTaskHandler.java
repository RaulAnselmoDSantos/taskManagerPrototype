package rasf.taskmanagerprototype.infrastructure.http.task;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import rasf.taskmanagerprototype.domain.task.TaskNotFoundException;

@RestControllerAdvice
public class GlobalExceptionTaskHandler {
    @ExceptionHandler(TaskNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleTaskNotFoundException(TaskNotFoundException e) {
        return e.getMessage();
    }
}
