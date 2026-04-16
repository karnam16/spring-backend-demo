package com.softwareengineer.demo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softwareengineer.demo.SoftwareEngineer;

@RestController
@RequestMapping("/api/software-engineers")
public class SoftwareEngineerController {

    @GetMapping({"/"})
    public List<SoftwareEngineer> getEngineers() {
        return List.of(
            new SoftwareEngineer(1, "Alice", "Java, Spring Boot"),
            new SoftwareEngineer(2, "Bob", "Python, Django"),
            new SoftwareEngineer(3, "Charlie", "JavaScript, React")
        );
    }
    
}
