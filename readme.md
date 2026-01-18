# REST Assured Automation Framework – FakerAPI

> **Enterprise-grade API Automation Framework** using **REST Assured + Java 11 + JUnit 5 + Allure**

Project ini dibuat dengan mindset **Senior Automation Engineer / SDET**, berfokus pada:
- Clean architecture
- Maintainability
- Defensive testing
- CI/CD readiness

API under test menggunakan **fakerapi.it** sebagai public mock API.

---

## 📌 Tech Stack

| Layer | Technology |
|------|-----------|
| Language | Java 11 (LTS) |
| Test Framework | JUnit 5 |
| API Testing | REST Assured 5.x |
| Build Tool | Maven |
| Reporting | Allure Report |
| Data Mapping | Jackson + Lombok |
| Design Pattern | Client Layer, Assertion Layer |

---

## 🧱 Project Structure

```
src
└── test
    ├── java
    │   └── com.automation.api
    │       ├── config
    │       │   ├── BaseTest.java
    │       │   └── EnvironmentConfig.java
    │       ├── clients
    │       │   ├── PersonClient.java
    │       │   └── AddressClient.java
    │       ├── models
    │       │   └── response
    │       │       ├── PersonsResponse.java
    │       │       ├── PersonData.java
    │       │       ├── AddressesResponse.java
    │       │       └── AddressData.java
    │       ├── assertions
    │       │   ├── PersonAssertion.java
    │       │   └── AddressAssertion.java
    │       ├── utils
    │       │   ├── RequestSpecFactory.java
    │       │   └── SchemaValidatorUtil.java
    │       └── tests
    │           ├── person
    │           │   └── GetPersonsTest.java
    │           └── address
    │               └── GetAddressesTest.java
    └── resources
        └── schemas
            ├── persons_schema.json
            └── addresses_schema.json
```

---

## 🧠 Design Principles (Senior Mindset)

### ✅ Separation of Concern
- **Test class** → hanya flow test
- **Client** → komunikasi API
- **Assertion** → validasi response
- **Utils** → reusable configuration

### ✅ Defensive Testing
- Null-safe assertion
- Tidak blind trust ke response
- Tahan perubahan minor API

### ✅ Future-proof
- `@JsonIgnoreProperties(ignoreUnknown = true)`
- Centralized request specification
- Schema validation sebagai contract testing ringan

---

## 🌍 Base URL Configuration

Base URL default:
```
https://fakerapi.it/api/v1
```

Override via command line:
```bash
mvn clean test -DbaseUrl=https://fakerapi.it/api/v1
```

---

## ▶️ How to Run Tests

### 1️⃣ Run All Tests

```bash
mvn clean test
```

### 2️⃣ Run Specific Test Class

```bash
mvn -Dtest=GetPersonsTest test
```

---

## 📊 Allure Report

### Generate & View Report (Live Server)

```bash
allure serve target/allure-results
```

### Generate Static Report

```bash
allure generate target/allure-results -o target/allure-report --clean
```

Buka:
```
target/allure-report/index.html
```

---

## 🧪 API Coverage

### ✔ Persons API
- Happy path
- Defensive assertion
- Schema validation
- Edge case ready

Endpoint:
```
GET /persons?_quantity={number}
```

### ✔ Addresses API
- Happy path
- Defensive assertion
- Schema validation

Endpoint:
```
GET /addresses?_quantity={number}
```

---

## 🚫 Anti-Patterns Avoided

❌ Hardcoded endpoint di test
❌ Assertion langsung di test class
❌ JSONPath string-based assertion
❌ Over-strict equality assertion
❌ Logging manual di setiap test

---

## 🚀 CI/CD Ready

Framework ini siap untuk:
- Jenkins
- GitHub Actions
- GitLab CI

Semua artifact berada di:
```
target/
```

---
