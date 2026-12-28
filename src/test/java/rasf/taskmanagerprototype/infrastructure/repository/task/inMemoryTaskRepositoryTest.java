package rasf.taskmanagerprototype.infrastructure.repository;

import rasf.taskmanagerprototype.domain.*;
import rasf.taskmanagerprototype.domain.task.TaskRepository;
import rasf.taskmanagerprototype.infrastructure.repository.task.inMemoryTaskRepository;

class inMemoryTaskRepositoryTest extends TaskRepositoryTest {

    @Override
    protected TaskRepository creatReepository() {
        return new inMemoryTaskRepository();
    }

}