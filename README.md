# Spring Boot REST Service Demo

A simple Spring Boot REST API demo.

## 🧰 Prerequisites

* Java 17+ (recommended)  
* Build tool: Gradle  
  (`build.gradle` → Gradle)

### 1) Run the application

./gradlew bootRun
# or, if Gradle is installed
gradle bootRun


## 🚀 Getting Started

### 1) Clone the repository
```bash
git clone <YOUR_REPO_URL>
cd <YOUR_PROJECT_DIR>
2) Run the application
bash
Copy
Edit
./gradlew bootRun
The app runs at http://localhost:8080.

🧪 API Example
GET /hello
Query param: name (optional, default = World)

Example
bash
Copy
Edit
curl "http://localhost:8080/hello"
# Hello World!

curl "http://localhost:8080/hello?name=Jojo"
# Hello Jojo!
📁 Project Structure
swift
Copy
Edit
src/main/java/com/example/demo/
 ├── DemoApplication.java
 └── HelloController.java
Example Code
DemoApplication.java

java
Copy
Edit
@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
HelloController.java

java
Copy
Edit
@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello(@RequestParam(value="name", defaultValue="World") String name) {
        return String.format("Hello %s!", name);
    }
}
🏗️ Build & Package
bash
Copy
Edit
./gradlew clean build
java -jar build/libs/*-SNAPSHOT.jar
🔒 .gitignore
gitignore
Copy
Edit
/build/
/bin/
.gradle/
.idea/
.vscode/
*.iml
*.log
.DS_Store
Thumbs.db
📝 Commit Convention
text
Copy
Edit
chore: initialize Spring Boot project
feat(controller): add HelloController with /hello endpoint
docs: update README
📚 References
Spring guide: Building a RESTful Web Service

Spring Boot Docs: https://docs.spring.io/spring-boot/

yaml
Copy
Edit

---

👉 이렇게 하면 Maven 관련 부분은 싹 정리됐고, Gradle 전용 README가 돼.  

혹시 너 지금 `build.gradle`이 **Groovy DSL**이야? 아니면 **Kotlin DSL (`build.gradle.kts`)** 써?








