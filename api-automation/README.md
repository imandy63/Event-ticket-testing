# Event Ticket API Automation Testing

### Tech Stack

- Java 17
- RestAssured
- JUnit 5
- Maven
- Allure Report

### Modules

- Authentication
- User
- Event
- Session
- Upload

### Folder Structure

- Client: API requests

- Step: Allure reporting layer

- Flow: Business workflow setup

- Test: Test execution

### Note

This file is missing due to size limitation of github

```
    api-automation/src/test/resources/file/image510mb.jpg
```

Please add it before run

### How to run

```
    mvn clean test
```

### Generate results

```
    allure serve target/allure-results --config allurerc.json
```

### Coverage

| Module  | Total | Automated |
| ------- | ----- | --------- |
| Auth    | 88    | 80        |
| User    | 23    | 21        |
| Event   | 82    | 75        |
| Session | 84    | 78        |
| Upload  | 4     | 4         |
| Total   | 281   | 258       |
