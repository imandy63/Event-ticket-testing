# Event Ticket API Testing Project

## Overview

Comprehensive API testing project for an Event Ticketing System, covering manual testing, automation testing, performance testing, and defect reporting.

### Project Statistics

- Total Test Cases: 281
- Automated Test Cases: 258
- Automation Coverage: 90.81%
- Bugs Found: 114

## Tools & Technologies

- Postman
- Java
- RestAssured
- JUnit 5
- Maven
- Allure Report
- K6

## Test Coverage

### Authentication

- Sign Up
- Sign In
- OTP Verification
- Password Reset
- Logout
- Token Validation

### User

- Get Profile
- Update Profile
- Upload Avatar

### Event

- Create Event
- Update Event
- Submit Event
- Publish Event
- Cancel Event

### Session

- Create Sessions
- Update Sessions
- Session Validation

### Upload

- Image Upload
- File Validation
- Size Validation

## Test Types

- Positive Testing
- Negative Testing
- Boundary Testing
- Validation Testing
- Authorization Testing
- Security Testing
- Business Logic Testing
- Performance Testing

## Project Structure

```text
docs/
api-automation/
k6/
postman/
```

## Reporting

- Allure Report
- Bug Report
- Test Summary Report
- Automation Coverage Report

## Results

- 253 automated test cases executed using RestAssured and JUnit 5 (with some extra tests for some cases).
- 114 defects identified across authentication, authorization, validation, security, and business logic areas.
- Performance validation performed using K6.
