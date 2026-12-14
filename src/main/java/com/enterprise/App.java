
package com.enterprise;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class App {

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    @GetMapping("/")
    public String home() {
        return """
                <html>
                <head>
                    <title>Enterprise CI/CD Web Application</title>
                </head>
                <body>
                    <h1>Enterprise CI/CD Web Application</h1>
                    <h2>Application Status: Running</h2>
                    <p>Build Tool: Maven</p>
                    <p>CI/CD Tool: Jenkins</p>
                    <p>Deployment: Docker</p>
                    <p>Environment: AWS EC2</p>
                </body>
                </html>
                """;
    }
}
