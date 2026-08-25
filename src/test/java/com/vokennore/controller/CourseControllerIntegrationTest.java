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
        @Sql(scripts = "classpath:sql/course-setup.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(scripts = "classpath:sql/course-cleanup.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
})
@WithMockUser(roles = "ADMIN")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CourseControllerIntegrationTest {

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
    void getByIdReturnsExistingCourse() throws Exception {
        mockMvc.perform(get("/api/courses/1001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Existing Course"));
    }

    @Test
    void updateReturnsUpdatedCourse() throws Exception {
        String requestBody = "{\"name\":\"Updated via MockMvc\",\"difficulty\":\"HARD\",\"description\":\"Updated\"}";

        mockMvc.perform(put("/api/courses/1001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated via MockMvc"))
                .andExpect(jsonPath("$.difficulty").value("HARD"));
    }

    @Test
    void getAllByDifficultyFiltersResults() throws Exception {
        mockMvc.perform(get("/api/courses").param("difficulty", "EASY"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.difficulty != 'EASY')]").isEmpty());
    }

    @Test
    void countLessonsReturnsCorrectCount() throws Exception {
        mockMvc.perform(get("/api/courses/1005/lessons-count"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value(2));
    }
}
