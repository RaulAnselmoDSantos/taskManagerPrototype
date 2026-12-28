package rasf.taskmanagerprototype.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import rasf.taskmanagerprototype.domain.task.Task;
import rasf.taskmanagerprototype.domain.task.TaskId;
import rasf.taskmanagerprototype.domain.task.TaskRepository;
import rasf.taskmanagerprototype.domain.task.TaskStatus;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public abstract class TaskRepositoryTest {

    TaskRepository repository;

    protected abstract TaskRepository creatReepository();

    @BeforeEach
    public void setUp() {
        this.repository = creatReepository();
    }

    @Test
    void shuld_save_and_retrieve_task_by_id() {
        //given
        var task = new Task("Passar na padaria", Optional.empty());

        //when
        var saved = repository.save(task);
        Optional<Task> result = repository.findById(saved.getId());

        //then
        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(task.getId());
        assertThat(result.get().getDescription()).isEqualTo(task.getDescription());
        assertThat(result.get().getStatus()).isEqualTo(task.getStatus());

    }

    @Test
    void should_find_all_persisted_tasks() {
        //given
        var task1 = new Task("Comprar Pia", Optional.of("Comprarar pia nova"));
        var task2 = new Task("Comprar Chuveiro", Optional.of("Comprarar chuveiro nova"));

        repository.save(task1);
        repository.save(task2);

        //when
        List<Task> result = repository.findAll();

        //then
        assertThat(result).hasSize(2);
        assertThat(result).extracting(Task::getId).containsExactlyInAnyOrder(task1.getId(), task2.getId());
    }

    @Test
    void should_delete_task_by_id() {
        //given
        var task = repository.save(new Task("Comprar Pia", Optional.empty()));
        var taskId = task.getId();

        //when
        repository.delete(taskId);
        Optional<Task> result = repository.findById(taskId);

        //then
        assertThat(result).isEmpty();
    }

    @Test
    void should_return_empty_when_searching_non_existent_task() {
        //given
        var nonExistentTask = new TaskId();

        //when
        Optional<Task> result = repository.findById(nonExistentTask);

        //then
        assertThat(result).isEmpty();
    }

    @Test
    void should_update_task_status_successfully() {
        //given
        var task = new Task("Comprar Pia", Optional.empty());

        task.setDescription(Optional.of("Não expirou"));
        task.setStatus(TaskStatus.IN_PROGRESS);

        //when
        repository.save(task);
        Optional<Task> result = repository.findById(task.getId());

        //then
        assertThat(result).isPresent();
        assertThat(result.get().getDescription()).isEqualTo(Optional.of("Não expirou"));
        assertThat(result.get().getStatus()).isEqualTo(TaskStatus.IN_PROGRESS);
    }
}