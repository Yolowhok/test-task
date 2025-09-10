package ru.estate.tasks.interfaces.rest.controller;

import ru.estate.tasks.domain.models.Task;
import ru.estate.tasks.application.usecase.TaskUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Collections;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskUseCase service;

    @Test
    void listToday_returnsOk() throws Exception {
        Task t = new Task(1L, "T", null, LocalDate.now(), false);
        when(service.listToday(null)).thenReturn(Collections.singletonList(t));

        mockMvc.perform(get("/api/tasks/today").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("T"));
    }
}


