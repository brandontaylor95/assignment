package nhs.application.assignment.controller;

import nhs.application.assignment.model.UserInfo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import static nhs.application.assignment.utils.Consts.*;

@Controller
@RequestMapping(StartController.PATH)
public class StartController {

    public static final String PATH = "/start";

    @GetMapping
    public ModelAndView get() {
        ModelAndView mv = new ModelAndView(PATH);
        mv.addObject(USER, new UserInfo());
        return mv;
    }

    @PostMapping
    public String post() {
        return REDIRECT + REGISTER;
    }
}
