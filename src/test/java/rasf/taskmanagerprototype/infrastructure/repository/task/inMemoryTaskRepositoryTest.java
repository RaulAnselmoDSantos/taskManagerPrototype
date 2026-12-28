package rasf.taskmanagerprototype.infrastructure.repository.task;

import rasf.taskmanagerprototype.domain.task.TaskRepository;
import rasf.taskmanagerprototype.domain.task.TaskRepositoryTest;

class inMemoryTaskRepositoryTest extends TaskRepositoryTest {

    @Override
    protected TaskRepository creatReepository() {
        return new inMemoryTaskRepository();
    }

}