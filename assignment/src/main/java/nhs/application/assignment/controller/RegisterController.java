package nhs.application.assignment.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nhs.application.assignment.mapper.ErrorResponseMapper;
import nhs.application.assignment.model.ErrorResponse;
import nhs.application.assignment.model.UserInfo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import static nhs.application.assignment.utils.Consts.*;

@Controller
@RequestMapping(REGISTER)
@Slf4j
@AllArgsConstructor
public class RegisterController {

    private final ErrorResponseMapper errorResponseMapper;

    @GetMapping
    public ModelAndView get(@ModelAttribute(USER) UserInfo userInfo) {
        ModelAndView modelAndView = new ModelAndView(REGISTER);
        modelAndView.addObject("errorResponse", new ErrorResponse(null, null));
        return new ModelAndView(REGISTER);
    }

    @PostMapping
    public String post(@Valid @ModelAttribute(USER) UserInfo userInfo, BindingResult result, RedirectAttributes redirectAttributes, Model model) {

        String view = REDIRECT + REGISTER;
        if (result.hasErrors()) {
            ErrorResponse errorResponse = errorResponseMapper.mapErrorResponse(result);
            log.info("Error Response: {}", errorResponse);
            redirectAttributes.addFlashAttribute("errorResponse", errorResponse);
            redirectAttributes.addFlashAttribute(USER, userInfo);
            redirectAttributes.addFlashAttribute("showErrors", true);
            return view;
        }
        redirectAttributes.addFlashAttribute("showSuccess", true);
        return view;
    }

}
