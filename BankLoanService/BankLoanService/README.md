# Bank Loan Service Application

A complete educational Java full-stack Maven project in the familiar `com.tka` layered style. It models loan applications and review; it is not a real bank or a production-ready lending platform. All rates and eligibility limits are fictional examples. Do not use real customer information.

## Stack and requirements

- Java 17, 21 or 25 (JDK, not JRE)
- Spring Boot 3.5.16, Spring MVC, Spring Data JPA, Hibernate
- JSP/JSTL, HTML, CSS, JavaScript; explicit Java getters/setters (no Lombok)
- Maven 3.6.3+ (or Eclipse's embedded Maven); internet access on first build for dependencies
- H2 persistent local database by default; optional MySQL 8 profile
- Embedded Tomcat; executable WAR packaging is intentional because JSP is not supported in a Spring Boot executable JAR.

## 1. Quick start in Eclipse / Spring Tool Suite (STS)

1. Extract the ZIP. In Eclipse choose File > Import > Maven > Existing Maven Projects.
2. Browse to the extracted `BankLoanService` folder (the folder containing `pom.xml`). Select the project and Finish.
3. Set the project JDK to Java 17, 21 or 25. Right-click project > Maven > Update Project if dependencies are not yet resolved. This corrected version does not require Lombok or annotation processing. Use a recent Eclipse release if running on JDK 25.
4. Right-click the project > Run As > Maven build...; enter `clean package` as Goals and run. This runs the included tests and produces `target/BankLoanService.war` if successful.
5. Open a terminal in the project folder and execute `java -jar target/BankLoanService.war`.
6. Open http://localhost:8080/ in a browser. No SQL setup is needed with the default H2 profile.

Alternative: run `src/main/java/com/tka/BankLoanServiceApplication.java` as Spring Boot App (STS), or Java Application. If JSPs cannot be resolved by the IDE launcher, use the executable WAR method above. Make sure the working directory is the project root. Stop any old application occupying port 8080 before launching, or pass `--server.port=8081`.

## 2. Run with Maven from a terminal

```shell
mvn clean package
java -jar target/BankLoanService.war
```

To run just the tests: `mvn test`. To stop the application: Ctrl+C.

## 3. Use MySQL instead (optional, matches classroom projects)

Start MySQL Server 8 locally and make sure you know its username/password. Open `src/main/resources/application-mysql.properties` and configure the credentials, or set the environment variables `DB_USERNAME` and `DB_PASSWORD` (preferred). With default credentials, user is root and password is blank; change them to match your installation. Never commit real passwords.

Windows PowerShell (from the project folder):

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="YOUR_MYSQL_PASSWORD"
mvn clean package
java -jar target/BankLoanService.war --spring.profiles.active=mysql
```

In Eclipse's Run Configurations, set Program arguments to `--spring.profiles.active=mysql` and set the environment variables on the Environment tab. The URL uses `createDatabaseIfNotExist=true`; MySQL creates `bankloan_db` automatically if the configured database user has CREATE privileges. Hibernate creates the tables automatically. There is no need to create tables manually in Workbench. If using a restricted database user, have an administrator create the database and grant the required permissions first. H2 and MySQL have separate data.

## 4. Demo logins (local use only)

| Portal | Username | Password | URL |
|---|---|---|---|
| Customer | demo | Demo@123 | http://localhost:8080/login |
| Admin | admin | Admin@123 | http://localhost:8080/admin/login |

New customers can register. The administrator and demo customer are seeded on first startup of each database. Passwords are hashed using BCrypt. To change the seed admin credentials, set `BANK_ADMIN_USERNAME` and `BANK_ADMIN_PASSWORD` before the first startup of a fresh database. Setting these variables later does not reset an existing account. To disable the creation of the demo customer on a new database, set `BANK_DEMO_SEED=false`. Existing demo accounts are not deleted by this setting. Do not expose these default accounts publicly.

## 5. Demonstrate the application

1. Open the customer portal and log in with the demo account, or register your own fictional customer.
2. Select Apply. Choose Personal loan, INR 100000, 12 months, monthly income INR 50000, and enter a sample purpose.
3. The live EMI estimate is INR 8,884.88 at the example 12% annual rate. Submit the form; the status is PENDING. The server calculates and saves the estimate itself.
4. Log out and sign in to the admin portal. Open the application, enter optional approval remarks, and approve it. Alternatively reject it and enter a reason.
5. Log back in as the same customer. My loans shows the updated decision. Pending loans can also be cancelled by their owner.
6. Try an invalid login, submitting an invalid amount, and opening an admin page from a customer session. The system validates input and restricts access.

## 6. Main project structure

```text
BankLoanService/
  pom.xml
  README.md
  src/main/java/com/tka/
    BankLoanServiceApplication.java
    config/       AppConfig, WebConfig, SessionInterceptor
    controller/   CustomerController, LoanController, AdminController
    dto/          RegisterForm, LoanForm
    model/        Customer, LoanApplication, Role, LoanType, LoanStatus
    repo/         CustomerRepo, LoanRepo
    services/     CustomerService, LoanService, EmiCalculator
  src/main/resources/
    application.properties
    application-mysql.properties
    static/css/style.css
    static/js/emi.js
  src/main/webapp/WEB-INF/jsp/
    index.jsp, login.jsp, register.jsp, home.jsp, profile.jsp
    apply-loan.jsp, my-loans.jsp, loan-detail.jsp, admin-home.jsp, error.jsp
    parts/       shared navigation, messages, loan cards and table
  src/test/java/com/tka/
    EmiCalculatorTest.java, LoanWorkflowTest.java
```

## 7. How the project works

Browser -> Controller -> Service -> Repository -> Hibernate/JPA -> Database.
The controller adds data to the Spring Model and returns a JSP view name. JSP renders the model with JSTL. POST requests are used for registration, login, loan submission, reviews and cancellation, with session-based access control and request tokens. The Customer and LoanApplication tables have a one-to-many logical relationship, implemented by `@ManyToOne` on LoanApplication. The status flow is PENDING -> APPROVED, REJECTED or CANCELLED. Final statuses cannot be changed. `@Version` prevents concurrent reviews from silently overwriting each other.

Main endpoints: `GET /`, `GET/POST /register`, `GET/POST /login`, `GET /customer/home`, `GET /customer/profile`, `GET /customer/loans`, `GET/POST /customer/loans/apply`, `GET /customer/loans/{id}`, `POST /customer/loans/{id}/cancel`, `GET/POST /admin/login`, `GET /admin/home`, `GET /admin/loans/{id}`, `POST /admin/loans/{id}/review`, `POST /logout`.

EMI = P * r * (1+r)^n / ((1+r)^n - 1), where P is principal, r is annual percentage / 1200, and n is months. The estimate rounds the monthly EMI to 2 decimal places, then multiplies by the tenure. It excludes fees, variable rates and final-instalment adjustments. This application does not transfer money or issue real loans.

## 8. Verification and limitations

The source ZIP is complete; the generated artifact is not a precompiled WAR. Java-only EMI logic was checked independently, XML and ZIP structure were validated, and the JavaScript syntax was checked. The full Spring Boot build, JSP rendering and MySQL integration were not run in the creation environment because Maven and dependency downloads were unavailable. The included JUnit and MockMvc tests are intended to run on your machine with Maven. `LoanWorkflowTest` exercises registration, hashed password, customer and admin login, application submission, cross-customer access, rejection validation, approval, tracking and logout. MockMvc does not execute JSP rendering; use the browser walkthrough to check the UI. This is a classroom project, not a production banking system: it does not include KYC, credit checks, disbursements, loan repayment collection, audit trails, HTTPS configuration or full production authentication controls.

## Corrected build

The four model and form classes now contain explicit Java constructors, getters and setters. Spring Boot was updated from 3.3.5 to 3.5.16 for Java 25 compatibility; the Maven compilation target remains Java 17. This revision has been statically checked, but the full Maven build and browser workflow have not been executed in the authoring environment (no Maven or dependency network access). Use the included launcher for a clean build and test run.
