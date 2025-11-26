package nhs.application.assignment.controller;

import jakarta.validation.Valid;
import nhs.application.assignment.model.UserInfo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static nhs.application.assignment.utils.Consts.REGISTER;

@RestController
@RequestMapping("/api")
public class RestRegisterController {

    @PostMapping(REGISTER)
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserInfo userInfo){
        return new ResponseEntity<>("Successfully registered your interest!", HttpStatus.OK);
    }
}
