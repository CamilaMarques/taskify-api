package com.taskify.taskifyapi;

import com.taskify.taskifyapi.controller.TaskController;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TaskifyApiApplicationTests {

    @Autowired
    private TaskController taskController;

    @Test
    void contextLoads() {
        Assertions.assertNotNull(taskController, "O controller de tarefas não deveria ser nulo!");
    }

}
