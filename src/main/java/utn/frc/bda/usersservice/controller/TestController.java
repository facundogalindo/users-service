package utn.frc.bda.usersservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/users/test")
    public String testConnection() {
        return "✅ Users Service OK";
    }
    @GetMapping("/test")
    public String testConnection2() {
        return "prueba 2";
    }
}