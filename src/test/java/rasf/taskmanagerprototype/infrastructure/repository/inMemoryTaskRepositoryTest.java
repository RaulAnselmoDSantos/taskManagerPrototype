package rasf.taskmanagerprototype.infrastructure.repository;

import rasf.taskmanagerprototype.domain.*;

class inMemoryTaskRepositoryTest extends TaskRepositoryTest {

    @Override
    protected TaskRepository creatReepository() {
        return new inMemoryTaskRepository();
    }

}