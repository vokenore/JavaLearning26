package com.vokennore.controller;

import com.vokennore.config.TestJpaConfig;
import com.vokennore.config.WebConfig;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlGroup;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {TestJpaConfig.class, WebConfig.class})
@WebAppConfiguration
@Transactional
@SqlGroup({
        @Sql(scripts = "classpath:sql/lesson-setup.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(scripts = "classpath:sql/lesson-cleanup.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
})
@WithMockUser(roles = "ADMIN")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class LessonControllerIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @BeforeAll
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext)
                .apply(springSecurity())
                .build();
    }

    @Test
    void getByIdReturnsExistingLesson() throws Exception {
        mockMvc.perform(get("/api/lessons/2001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Fixture Lesson 1"))
                .andExpect(jsonPath("$.courseId").value(2001));
    }

    @Test
    void updateReturnsUpdatedLesson() throws Exception {
        String requestBody = "{\"courseId\":2001,\"name\":\"Updated via MockMvc\",\"chapter\":9,\"content\":\"Updated\"}";

        mockMvc.perform(put("/api/lessons/2001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated via MockMvc"))
                .andExpect(jsonPath("$.chapter").value(9));
    }

    @Test
    void getAllByCourseIdFiltersResults() throws Exception {
        mockMvc.perform(get("/api/lessons").param("courseId", "2001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void countTasksReturnsCorrectCount() throws Exception {
        mockMvc.perform(get("/api/lessons/2003/tasks-count"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value(2));
    }
}
