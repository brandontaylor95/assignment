package nhs.application.assignment.controller;

import com.github.javafaker.Faker;
import nhs.application.assignment.mapper.ErrorResponseMapper;
import nhs.application.assignment.model.UserInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;


import static nhs.application.assignment.utils.Consts.REGISTER;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest
public class RegisterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ErrorResponseMapper errorResponseMapper;

    private final Faker faker = new Faker();

    @Test
    public void shouldSuccessfullyGetRegisterPage() throws Exception {
        mockMvc.perform(get(REGISTER)
                .flashAttr("user", new UserInfo()))
                .andExpect(status().isOk());
    }

    @Test
    public void shouldRedirectWithCorrectInfo() throws Exception {
        mockMvc.perform(post(REGISTER)
                .param("password", "password")
                .param("confirmedPassword","password")
                .param("email", faker.internet().emailAddress()))
                .andExpect(status().is3xxRedirection());
    }

    @Test
    public void shouldRedirectWithIncorrectPassword() throws Exception {

        mockMvc.perform(post(REGISTER)
                .param("password", "password")
                .param("confirmedPassword", "wrongpassword")
                .param("email", faker.internet().emailAddress()))
                .andExpect(status().is3xxRedirection());
    }
}
