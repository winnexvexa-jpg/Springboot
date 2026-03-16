package example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigTestController {

    private final Students students;

    public ConfigTestController(Students students) {
        this.students = students;
    }

    @GetMapping("/config")
    public String showConfig() {
        return "App name: " + students.getName() + " Max Limit: " + students.getLimit();
    }
}