package rasf.taskmanagerprototype.application;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import rasf.taskmanagerprototype.application.task.CreateTaskUseCase;
import rasf.taskmanagerprototype.application.task.input.CreateTaskInput;
import rasf.taskmanagerprototype.application.task.output.TaskOutput;
import rasf.taskmanagerprototype.domain.task.Task;
import rasf.taskmanagerprototype.domain.task.TaskRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class CreateTaskUseCaseTest {

    @Mock
    TaskRepository repository;

    @InjectMocks
    CreateTaskUseCase useCase;

    @Test
    void should_create_task_usecase_seccessuflly() {
        // given
        var input = new CreateTaskInput("Estudor Java", Optional.of("Finalizar o modulo"));

        //Simulando o repository
        when(repository.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // when
        TaskOutput output = useCase.execute(input);

        //then
        assertNotNull(output);
        assertNotNull(output.id());
        assertEquals("Estudor Java", output.title());
        assertEquals(Optional.of("Finalizar o modulo"), output.description());

        verify(repository, times(1)).save(any(Task.class));
    }
}