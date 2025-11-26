package nhs.application.assignment.controller;

import com.github.javafaker.Faker;
import nhs.application.assignment.mapper.ErrorResponseMapper;
import nhs.application.assignment.model.ErrorResponse;
import nhs.application.assignment.model.UserInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static nhs.application.assignment.utils.Consts.REGISTER;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
public class RestRegisterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ErrorResponseMapper errorResponseMapper;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private final Faker faker = new Faker();

    @Test
    public void shouldReturnSuccessfulMessageResponse() throws Exception {
        UserInfo userInfo = getUserInfo();
        userInfo.setEmail(faker.internet().emailAddress());
        userInfo.setPassword("password");
        userInfo.setConfirmedPassword("password");

        mockMvc.perform(post("/api" + REGISTER)
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(objectMapper.writeValueAsBytes(userInfo)))
                .andExpect(status().isOk());
    }

    @Test
    public void shouldReturnBadRequestResponse() throws Exception {
        UserInfo userInfo = getUserInfo();
        userInfo.setEmail(faker.internet().emailAddress());
        userInfo.setPassword("password");

        mockMvc.perform(post("/api" + REGISTER)
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(objectMapper.writeValueAsBytes(userInfo)))
                .andExpect(status().isBadRequest());
    }

    private UserInfo getUserInfo() {
        return new UserInfo();
    }
}
