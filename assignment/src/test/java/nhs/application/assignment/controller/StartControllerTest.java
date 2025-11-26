package nhs.application.assignment.controller;

import nhs.application.assignment.mapper.ErrorResponseMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
public class StartControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ErrorResponseMapper errorResponseMapper;

    @Test
    public void shouldSuccessfullyGetStartPage() throws Exception {
        mockMvc.perform(get("/start"))
                .andExpect(status().isOk());
    }

    @Test
    public void shouldSuccessfullyPostStartPage() throws Exception {
        mockMvc.perform(post("/start"))
                .andExpect(status().is3xxRedirection());
    }
}
