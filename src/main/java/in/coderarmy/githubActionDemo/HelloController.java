package in.coderarmy.githubActionDemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Coder Army! Welcome back. How are You? shubham, do you remember me?";
    }

    @GetMapping("/bye")
    public String bye() {
        return "Bye Bye!";
    }

    @GetMapping("/hi")
    public String hi() {
        return "I am saying Hi!";
    }

    @GetMapping("/hi_again")
    public String hi_again() {
        return "I am saying Hi again!";
    }
}
