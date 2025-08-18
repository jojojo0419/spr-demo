# Spring Boot REST Service Demo
---

A simple Spring Boot REST API demo.

## 🧰 Prerequisites

* Java 17+ (recommended)  
* Build tool: Gradle  

### 1) Run the application

```bash
./gradlew bootRun
```
The app runs at http://localhost:8080.

## 🚀 Getting Started

### API Example
GET /hello
Query param: name (optional, default = World)

### 📁 Project Structure
```bash
src/main/java/com/example/demo/
 ├── DemoApplication.java
 └── HelloController.java
Example Code
DemoApplication.java
```

```bash
@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
HelloController.java
```

```bash
@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello(@RequestParam(value="name", defaultValue="World") String name) {
        return String.format("Hello %s!", name);
    }
}
```

docs: update README
📚 References
Spring guide: Building a RESTful Web Service

Spring Boot Docs: https://docs.spring.io/spring-boot/

---





