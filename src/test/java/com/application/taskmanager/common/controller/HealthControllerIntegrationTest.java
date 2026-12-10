package com.application.taskmanager.common.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class HealthControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @ParameterizedTest
    @ValueSource(strings = {
            "/",
            "/healthz",
            "/health",
            "/api/health",
            "/api/v1/health"
    })
    @DisplayName("All health endpoints should be publicly accessible without JWT and return UP")
    void healthEndpointsArePermittedAndReturnUp(String path) throws Exception {
        mockMvc.perform(get(path))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.service").value("task-reminder-backend"))
                .andExpect(jsonPath("$.database").value("UP"));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "/ping",
            "/health/ping",
            "/api/health/ping",
            "/api/v1/health/ping"
    })
    @DisplayName("Lightweight ping endpoints should be publicly accessible and return UP")
    void pingEndpointsArePermittedAndReturnUp(String path) throws Exception {
        mockMvc.perform(get(path))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.service").value("task-reminder-backend"));
    }
}
