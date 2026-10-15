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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {TestJpaConfig.class, WebConfig.class})
@WebAppConfiguration
@Transactional
@SqlGroup({
        @Sql(scripts = "classpath:sql/subscription-setup.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD),
        @Sql(scripts = "classpath:sql/subscription-cleanup.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
})
@WithMockUser(roles = "ADMIN")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class SubscriptionControllerIntegrationTest {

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
    void getByCompositeKeyReturnsSubscription() throws Exception {
        mockMvc.perform(get("/api/subscriptions/7001/7001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userId").value(7001))
                .andExpect(jsonPath("$.courseId").value(7001));
    }

    @Test
    void createNewSubscriptionBetweenExistingUserAndCourse() throws Exception {
        String requestBody = "{\"userId\":7001,\"courseId\":7002,\"startDate\":\"2026-01-01\",\"isFinished\":false}";

        mockMvc.perform(post("/api/subscriptions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userId").value(7001))
                .andExpect(jsonPath("$.courseId").value(7002));
    }

    @Test
    void deleteReturns204() throws Exception {
        mockMvc.perform(delete("/api/subscriptions/7001/7001"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/subscriptions/7001/7001"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(username = "sub-mentor@example.com", roles = "MENTOR")
    void mentorUpdatesProgressOfOwnSubscription() throws Exception {
        mockMvc.perform(patch("/api/subscriptions/7001/7001/progress")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"currentLesson\":7001,\"isFinished\":true}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.currentLesson").value(7001))
                .andExpect(jsonPath("$.isFinished").value(true));
    }

    @Test
    @WithMockUser(username = "sub-other-mentor@example.com", roles = "MENTOR")
    void mentorCannotUpdateProgressOfForeignSubscription() throws Exception {
        mockMvc.perform(patch("/api/subscriptions/7001/7001/progress")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"isFinished\":true}"))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.message").exists());
    }

    @Test
    @WithMockUser(username = "sub-student@example.com", roles = "STUDENT")
    void studentCannotUpdateProgress() throws Exception {
        mockMvc.perform(patch("/api/subscriptions/7001/7001/progress")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"isFinished\":true}"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "sub-mentor@example.com", roles = "MENTOR")
    void mentorRejectsLessonFromAnotherCourse() throws Exception {
        mockMvc.perform(patch("/api/subscriptions/7001/7001/progress")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"currentLesson\":7002}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(username = "sub-student@example.com", roles = "STUDENT")
    void studentCannotListAllSubscriptions() throws Exception {
        mockMvc.perform(get("/api/subscriptions"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "sub-student@example.com", roles = "STUDENT")
    void studentSeesOnlyOwnSubscriptionsInMy() throws Exception {
        mockMvc.perform(get("/api/subscriptions/my"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].userId").value(7001));
    }

    @Test
    @WithMockUser(username = "sub-other-mentor@example.com", roles = "MENTOR")
    void foreignMentorCannotReadSubscription() throws Exception {
        mockMvc.perform(get("/api/subscriptions/7001/7001"))
                .andExpect(status().isForbidden());
    }

    @Test
    void adminCannotAssignNonMentorAsMentor() throws Exception {
        String requestBody = "{\"userId\":7001,\"courseId\":7002,\"startDate\":\"2026-01-01\",\"isFinished\":false,\"mentorId\":7001}";

        mockMvc.perform(post("/api/subscriptions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }
}
