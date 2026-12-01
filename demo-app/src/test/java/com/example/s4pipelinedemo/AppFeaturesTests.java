package com.example.s4pipelinedemo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.info.BuildProperties;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "demo.environment=test")
@AutoConfigureMockMvc
class AppFeaturesTests {
    @Autowired private MockMvc mockMvc;
    @Autowired private BuildProperties build;

    @Test void exposesPackagedVersionAndConfiguredEnvironment() throws Exception {
        mockMvc.perform(get("/api/info")).andExpect(status().isOk())
            .andExpect(jsonPath("$.version").value(build.getVersion()))
            .andExpect(jsonPath("$.environment").value("test"));
    }
    @Test void secondPageHasCorrectOffset() throws Exception {
        mockMvc.perform(get("/api/tickets?page=2&size=2")).andExpect(status().isOk())
            .andExpect(jsonPath("$.total").value(5))
            .andExpect(jsonPath("$.items[0]").value("ticket-003"))
            .andExpect(jsonPath("$.items[1]").value("ticket-004"));
    }
    @Test void invalidPageIsRejected() throws Exception {
        mockMvc.perform(get("/api/tickets?page=0&size=2")).andExpect(status().isBadRequest());
    }
}
