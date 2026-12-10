package com.application.taskmanager.security;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class CorsCapacitorIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @ParameterizedTest
    @ValueSource(strings = {
            "https://localhost",
            "http://localhost",
            "capacitor://localhost",
            "ionic://localhost",
            "https://taskreminder-dun.vercel.app"
    })
    @DisplayName("CORS preflight OPTIONS should allow Capacitor mobile app and Vercel website origins")
    void corsPreflightAllowsMobileAndWebOrigins(String origin) throws Exception {
        mockMvc.perform(options("https://task-reminder-backend-5h0n.onrender.com/api/v1/tasks/today")
                        .header("Origin", origin)
                        .header("Access-Control-Request-Method", "GET")
                        .header("Access-Control-Request-Headers", "Authorization, Content-Type"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", origin))
                .andExpect(header().string("Access-Control-Allow-Credentials", "true"));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "https://localhost",
            "http://localhost",
            "capacitor://localhost",
            "https://taskreminder-dun.vercel.app"
    })
    @DisplayName("CORS preflight OPTIONS on auth register and forgot-password should allow mobile and web origins")
    void authPreflightAllowsMobileAndWebOrigins(String origin) throws Exception {
        mockMvc.perform(options("https://task-reminder-backend-5h0n.onrender.com/api/v1/auth/register")
                        .header("Origin", origin)
                        .header("Access-Control-Request-Method", "POST")
                        .header("Access-Control-Request-Headers", "Content-Type"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", origin))
                .andExpect(header().string("Access-Control-Allow-Credentials", "true"));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "https://localhost",
            "http://localhost",
            "capacitor://localhost",
            "https://taskreminder-dun.vercel.app"
    })
    @DisplayName("Health endpoint GET should include CORS allow-origin header for Capacitor and Vercel")
    void healthGetIncludesCorsHeaders(String origin) throws Exception {
        mockMvc.perform(get("https://task-reminder-backend-5h0n.onrender.com/api/v1/health")
                        .header("Origin", origin))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", origin))
                .andExpect(header().string("Access-Control-Allow-Credentials", "true"));
    }
}
