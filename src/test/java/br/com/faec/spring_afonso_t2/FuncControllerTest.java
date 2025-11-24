package br.com.faec.spring_afonso_t2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// ADICIONE classes = SpringAfonsoApplication.class
@SpringBootTest(classes = SpringAfonsoT2Application.class)
class FuncControllerTest {

    private FuncController taskController;

    @BeforeEach
    void setUp() {
        taskController = new FuncController();
    }

    @Test
    void testGetAllTasks_WhenNoTasks_ReturnsEmptyList() {
        List<Func> result = taskController.getAllTasks();
        assertTrue(result.isEmpty());
    }

    @Test
    void testCreateTask() {
        Func newTask = new Func();
        newTask.setTitle("Test Task");
        newTask.setDescription("Test Description");
        
        Func result = taskController.createTask(newTask);
        
        assertNotNull(result.getId());
        assertEquals("Test Task", result.getTitle());
    }

    @Test
    void testGetTaskById() {
        Func newTask = new Func();
        newTask.setTitle("Find Me");
        Func created = taskController.createTask(newTask);
        
        Func found = taskController.getTaskById(created.getId());
        
        assertNotNull(found);
        assertEquals(created.getId(), found.getId());
    }

    @Test
    void testGetTaskById_NotFound() {
        Func result = taskController.getTaskById(999L);
        assertNull(result);
    }
}