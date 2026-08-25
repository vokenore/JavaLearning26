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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {TestJpaConfig.class, WebConfig.class})
@WebAppConfiguration
@Transactional
@SqlGroup({
        @Sql(scripts = "classpath:sql/homework-setup.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(scripts = "classpath:sql/homework-cleanup.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
})
@WithMockUser(roles = "ADMIN")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class HomeworkControllerIntegrationTest {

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
    void getByIdReturnsExistingHomework() throws Exception {
        mockMvc.perform(get("/api/homeworks/6001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").value("Existing homework"));
    }

    @Test
    void createNewHomeworkForLessonWithoutOne() throws Exception {
        String requestBody = "{\"lessonId\":6002,\"content\":\"New homework\",\"answer\":\"New answer\"}";

        mockMvc.perform(post("/api/homeworks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lessonId").value(6002))
                .andExpect(jsonPath("$.content").value("New homework"));
    }

    @Test
    void deleteReturns204() throws Exception {
        mockMvc.perform(delete("/api/homeworks/6001"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/homeworks/6001"))
                .andExpect(status().isNotFound());
    }
}
