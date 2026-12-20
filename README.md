#  Password Strength Checker GUI
### A JavaFX-Based Desktop Application for Password Strength Evaluation

![Java](https://img.shields.io/badge/Java-17-orange)
![JavaFX](https://img.shields.io/badge/JavaFX-21-blue)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36)
![Project](https://img.shields.io/badge/Project-Cybersecurity-green)
![Status](https://img.shields.io/badge/Status-Completed-success)

---

##  Table of Contents

1. [Project Overview](#-project-overview)
2. [Problem Statement](#-problem-statement)
3. [Project Objectives](#-project-objectives)
4. [Key Features](#-key-features)
5. [Application Preview](#-application-preview)
6. [System Architecture](#-system-architecture)
7. [Technologies and Tools](#-technologies-and-tools)
8. [Password Evaluation Methodology](#-password-evaluation-methodology)
9. [Password Strength Classification](#-password-strength-classification)
10. [Detailed Implementation](#-detailed-implementation)
11. [Application Workflow](#-application-workflow)
12. [Project Structure](#-project-structure)
13. [Installation and Configuration](#-installation-and-configuration)
14. [Running the Application](#-running-the-application)
15. [Security Analysis](#-security-analysis)
16. [Testing and Validation](#-testing-and-validation)
17. [Current Limitations](#-current-limitations)
18. [Future Enhancements](#-future-enhancements)
19. [Learning Outcomes](#-learning-outcomes)
20. [Author](#-author)

---

##  Project Overview

The **Password Strength Checker GUI** is a Java-based desktop application developed using JavaFX to evaluate the strength of user-entered passwords.

Passwords are one of the most important security mechanisms used to protect online accounts, applications, and sensitive information. However, users sometimes create passwords that are short, predictable, or contain insufficient character combinations.

This application was developed to demonstrate how basic password security requirements can be evaluated programmatically through a graphical user interface.

The application analyzes a password against five predefined criteria:

- Minimum password length
- Uppercase letter presence
- Lowercase letter presence
- Numeric character presence
- Special character presence

Each satisfied criterion contributes one point to the total password strength score.

After evaluating the password, the application displays:

- A password strength classification.
- A visual progress bar representing the score.
- Feedback identifying missing password requirements.

The application combines Java programming, JavaFX GUI development, regular expressions, conditional logic, and basic cybersecurity concepts.

##  Problem Statement

Weak passwords can make user accounts more vulnerable to unauthorized access.

Many users create passwords without considering important security characteristics such as length, character diversity, and predictability.

Although password policies often define minimum requirements, users may not understand which requirements their passwords fail to satisfy.

This project addresses that educational problem by providing a simple graphical tool that evaluates password characteristics and gives immediate feedback.

The application helps users understand basic password construction principles and encourages better password creation practices.

##  Project Objectives

The main objectives of this project are:

1. Develop a desktop application using Java and JavaFX.
2. Implement password validation using Java conditional statements and regular expressions.
3. Evaluate passwords against multiple security requirements.
4. Calculate a numerical score based on satisfied criteria.
5. Display password strength through a graphical progress indicator.
6. Provide feedback about missing password requirements.
7. Understand the importance of password complexity in cybersecurity.
8. Apply software development and GUI design concepts in a practical application.

---

##  Key Features

### 1. Password Input Interface

The application provides a JavaFX `PasswordField` that allows users to enter passwords.

The password field masks entered characters to prevent the password from being displayed as ordinary visible text.

### 2. Password Length Validation

The application checks whether the password contains at least eight characters.

This is one of the five criteria used in the evaluation process.

### 3. Uppercase Letter Detection

The application checks whether the password contains at least one uppercase English letter (A–Z).

### 4. Lowercase Letter Detection

The application checks whether the password contains at least one lowercase English letter (a–z).

### 5. Numeric Character Detection

The application verifies whether the password contains at least one numerical digit (0–9).

### 6. Special Character Detection

The application checks for at least one character from the following supported set:

`@ # $ % !`

### 7. Automatic Strength Calculation

Each satisfied criterion contributes one point.

The maximum possible score is five.

### 8. Visual Progress Indicator

A JavaFX `ProgressBar` visually represents the password evaluation score.

The progress value is calculated from the score divided by five.

### 9. Password Strength Classification

The application classifies the evaluated password into three categories:

- Weak
- Medium
- Strong

### 10. Missing Requirement Feedback

The application displays a message identifying which password requirements are missing.

This helps users understand how they can improve their password according to the implemented rules.

### 11. Custom Graphical Interface

The interface uses JavaFX controls and an external CSS stylesheet to provide a customized desktop application design.

---

##  Application Preview

The application interface includes:

- A customized background image.
- A central white card panel.
- A password input field.
- A password evaluation button.
- A visual progress bar.
- A result label displaying the strength classification.

  ##  Application Screenshots

### Weak Password
![Weak Password](screenshots/weak-password.png)

### Medium Password
![Medium Password](screenshots/medium-password.png)

### Strong Password
![Strong Password](screenshots/strong-password.png)

### Interface Components

| UI Component | Description |
|---|---|
| Application Title | Displays the application name |
| PasswordField | Accepts masked password input |
| Check Strength Button | Starts password evaluation |
| ProgressBar | Shows the calculated strength score |
| Result Label | Displays the strength classification |
| Feedback Message | Identifies missing requirements |

**Screenshot:** Add an actual screenshot of the running application here.

```markdown
![Password Strength Checker GUI](screenshots/password-strength-checker.png)
```

The screenshot path above is a suggested location. Add the screenshot to the repository before using this image reference.

---

##  System Architecture

The application follows a simple event-driven architecture using JavaFX.

The user interacts with the graphical interface, and the application processes the entered password through its validation method.

### Architecture Diagram

```mermaid
flowchart TD
    A[Application Launch] --> B[JavaFX GUI Initialization]
    B --> C[Display Password Input Interface]

    C --> D[User Enters Password]
    D --> E[Click Check Strength Button]

    E --> F[updateStrength Method]

    F --> G[Password Validation]

    G --> H[Check Password Length]
    G --> I[Check Uppercase Letters]
    G --> J[Check Lowercase Letters]
    G --> K[Check Numeric Characters]
    G --> L[Check Special Characters]

    H --> M[Calculate Total Score]
    I --> M
    J --> M
    K --> M
    L --> M

    M --> N[Update Progress Bar]
    M --> O[Classify Password Strength]

    O --> P{Calculated Score}

    P -->|0 to 2| Q[Weak Password]
    P -->|3 to 4| R[Medium Password]
    P -->|5| S[Strong Password]

    Q --> T[Display Result and Feedback]
    R --> T
    S --> T
```

### Main Processing Components

**1. Presentation Layer**

Responsible for displaying the JavaFX graphical interface.

It includes the password field, button, progress bar, labels, and layout containers.

**2. Input Handling Layer**

Receives the password entered by the user and handles the button click event.

**3. Password Evaluation Layer**

The `updateStrength()` method evaluates the password against the five predefined criteria.

**4. Result Presentation Layer**

Updates the progress bar and displays the final strength classification and feedback.

---

##  Technologies and Tools

| Technology | Version | Purpose |
|---|---|---|
| Java | 17 | Core application programming |
| JavaFX | 21 | Desktop graphical user interface |
| Maven | Maven project configuration | Dependency management |
| CSS | CSS styling | Interface customization |
| IntelliJ IDEA | Development environment | Coding and project management |
| Git | Version control | Source code tracking |
| GitHub | Repository hosting | Project management and sharing |

### Main Dependencies

**JavaFX Controls**

Used to create interface components such as:

- PasswordField
- Button
- Label
- ProgressBar

**JavaFX FXML**

Included as a project dependency for JavaFX interface development. The current application builds its interface programmatically and does not use an FXML layout file.

---

##  Password Evaluation Methodology

The core functionality of the application is implemented inside the `updateStrength()` method.

This method receives three parameters:

```java
private void updateStrength(
    String password,
    Label label,
    ProgressBar bar
)
```

### Method Parameters

| Parameter | Description |
|---|---|
| password | User-entered password |
| label | JavaFX label used to display the result |
| bar | JavaFX progress bar used to show the score |

### Step 1: Initialize the Score

The evaluation begins with a score of zero.

```java
int score = 0;
StringBuilder feedback = new StringBuilder("Missing: ");
```

The score increases when an individual password requirement is satisfied.

The feedback string stores information about missing requirements.

### Step 2: Validate Password Length

```java
boolean hasLength = password.length() >= 8;
```

The application checks whether the password contains at least eight characters.

If the requirement is satisfied, one point is awarded.

### Step 3: Detect Uppercase Characters

```java
boolean hasUpper = password.matches(".*[A-Z].*");
```

The regular expression checks whether the password contains at least one uppercase English letter.

### Step 4: Detect Lowercase Characters

```java
boolean hasLower = password.matches(".*[a-z].*");
```

This condition checks for at least one lowercase English letter.

### Step 5: Detect Numeric Characters

```java
boolean hasNumber = password.matches(".*[0-9].*");
```

The expression checks whether the password contains at least one digit from zero to nine.

### Step 6: Detect Special Characters

```java
boolean hasSpecial = password.matches(".*[@#$%!].*");
```

This condition checks whether the password contains at least one supported special character.

### Step 7: Calculate the Total Score

```java
if (hasLength) score++;
else feedback.append("8+ chars, ");

if (hasUpper) score++;
else feedback.append("uppercase, ");

if (hasLower) score++;
else feedback.append("lowercase, ");

if (hasNumber) score++;
else feedback.append("number, ");

if (hasSpecial) score++;
else feedback.append("special char, ");
```

Each satisfied requirement increases the score by one.

If a requirement is not satisfied, the application adds it to the feedback message.

### Step 8: Update the Progress Bar

```java
bar.setProgress(score / 5.0);
```

The score is divided by five to calculate a progress value between zero and one.

For example:

- Score 1 → 20% progress
- Score 2 → 40% progress
- Score 3 → 60% progress
- Score 4 → 80% progress
- Score 5 → 100% progress

### Step 9: Display the Strength Result

The application uses conditional statements to determine the final password strength.

```java
if (score <= 2) {
    // Weak Password
}
else if (score <= 4) {
    // Medium Password
}
else {
    // Strong Password
}
```

The result label is updated with a corresponding message and text color.

---

##  Password Strength Classification

The application uses the following scoring model:

| Score | Progress | Classification | Display Color |
|---:|---:|---|---|
| 0 | 0% | Weak | Red |
| 1 | 20% | Weak | Red |
| 2 | 40% | Weak | Red |
| 3 | 60% | Medium | Orange |
| 4 | 80% | Medium | Orange |
| 5 | 100% | Strong | Green |

### Illustrative Examples

The following are fictional examples demonstrating how the scoring rules work. They are not test results from an independently executed test suite.

| Example Password | Length | Uppercase | Lowercase | Number | Special | Score | Result |
|---|---|---|---|---|---|---:|---|
| `hello` | ❌ | ❌ | ✅ | ❌ | ❌ | 1/5 | Weak |
| `hello123` | ✅ | ❌ | ✅ | ✅ | ❌ | 3/5 | Medium |
| `Hello123` | ✅ | ✅ | ✅ | ✅ | ❌ | 4/5 | Medium |
| `Hello@123` | ✅ | ✅ | ✅ | ✅ | ✅ | 5/5 | Strong |

**Important:** These classifications represent the application's rule-based scoring system, not a guarantee of actual password security.

A password can satisfy all five requirements and still be predictable or commonly used.

---

##  Detailed Implementation

### 1. JavaFX Application Initialization

The application extends the JavaFX `Application` class.

```java
public class PasswordCheckerGUI extends Application {

    @Override
    public void start(Stage stage) {
        // GUI initialization
    }
}
```

The `start()` method creates and displays the main application window.

### 2. User Interface Layout

The application uses JavaFX layout containers.

**VBox**

Organizes the interface components vertically.

**Scene**

Defines the application scene and its dimensions.

**Stage**

Represents the main application window.

The application creates a window with an initial size of 420 × 320 pixels.

### 3. Button Event Handling

The Check Strength button uses JavaFX event handling.

```java
checkBtn.setOnAction(e ->
    updateStrength(
        passwordField.getText(),
        strengthLabel,
        progressBar
    )
);
```

When the user clicks the button, the entered password is passed to the evaluation method.

### 4. Password Validation Using Regular Expressions

Regular expressions are used to identify specific character patterns.

| Expression | Purpose |
|---|---|
| `.*[A-Z].*` | Detect uppercase letters |
| `.*[a-z].*` | Detect lowercase letters |
| `.*[0-9].*` | Detect numeric digits |
| `.*[@#$%!].*` | Detect supported special characters |

### 5. CSS-Based Interface Styling

The application uses an external stylesheet named `style.css`.

The stylesheet provides:

- Background image configuration.
- Background positioning and sizing.
- Semi-transparent white card styling.
- Rounded corners.
- Shadow effects.
- Customized interface appearance.

Example:

```css
.card {
    -fx-background-color: rgba(255, 255, 255, 0.9);
    -fx-background-radius: 15;
    -fx-padding: 20;
    -fx-effect: dropshadow(
        gaussian,
        rgba(0,0,0,0.3),
        15,
        0.3,
        0,
        4
    );
}
```

This styling creates a central card-like interface over the background image.

---

##  Application Workflow

The application follows this sequence:

1. **Launch:** The JavaFX application starts.
2. **Initialization:** The main window and interface components are created.
3. **Input:** The user enters a password.
4. **Action:** The user clicks the Check Strength button.
5. **Validation:** The application evaluates the five password requirements.
6. **Scoring:** One point is awarded for every satisfied criterion.
7. **Progress Update:** The progress bar reflects the calculated score.
8. **Classification:** The password is classified as Weak, Medium, or Strong.
9. **Feedback:** The application displays the result and missing requirements.

---

##  Project Structure

```text
PasswordStrengthCheckerGUI/
│
├── .gitignore
│
├── pom.xml
│
├── src/
│   │
│   ├── main/
│   │   │
│   │   ├── java/
│   │   │   └── PasswordCheckerGUI.java
│   │   │
│   │   └── resources/
│   │       ├── password.jpg
│   │       └── style.css
│   │
│   └── test/
│       └── java/
│
└── target/ (Generated during Maven builds; excluded from Git)
```

### File Responsibilities

| File / Directory | Description |
|---|---|
| `PasswordCheckerGUI.java` | Main JavaFX application and password evaluation logic |
| `pom.xml` | Maven project configuration and JavaFX dependencies |
| `style.css` | Styles the graphical interface |
| `password.jpg` | Background image used by the interface |
| `.gitignore` | Excludes generated and IDE-specific files |
| `src/test/java` | Intended location for automated tests |

---

##  Installation and Configuration

### Prerequisites

Before running the project, install:

- Java Development Kit (JDK) 17 or a compatible Java environment.
- Apache Maven.
- IntelliJ IDEA or another Java IDE.

The project uses JavaFX 21 dependencies configured through Maven.

### Step 1: Clone the Repository

```bash
git clone https://github.com/HAsethmi/Password-Strength-Checker-GUI.git
```

### Step 2: Open the Project Directory

```bash
cd Password-Strength-Checker-GUI
```

### Step 3: Import the Maven Project

Open the project in IntelliJ IDEA.

Allow Maven to resolve the dependencies specified in `pom.xml`.

### Step 4: Verify Java and Maven

```bash
java -version
```

```bash
mvn -version
```

Ensure the required Java environment and Maven installation are available.

---

##  Running the Application

### Option 1: Using IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Wait for Maven dependencies to load.
3. Open `PasswordCheckerGUI.java`.
4. Locate the `main()` method.
5. Run the `PasswordCheckerGUI` class.
6. The JavaFX application window should appear.

### Option 2: Using Maven

Build the application:

```bash
mvn clean package
```

Run the JavaFX application:

```bash
mvn javafx:run
```

The JavaFX Maven plugin is configured in the project to launch `PasswordCheckerGUI`.

**Note:** Maven must be installed and available through the system PATH for these commands to work.

---

##  Security Analysis

Password strength evaluation is an important part of basic cybersecurity awareness.

This application demonstrates several password security concepts.

### 1. Password Masking

The application uses JavaFX `PasswordField` to mask characters while the user types.

This helps reduce accidental visual exposure of the password on screen.

### 2. Local Evaluation

The displayed application code evaluates the password within the desktop application.

It does not implement a database, password storage mechanism, or network transmission.

### 3. Password Complexity

The application checks character diversity using uppercase letters, lowercase letters, numbers, and supported special characters.

### 4. Password Length

The application enforces an eight-character minimum as one of its scoring criteria.

### 5. Security Awareness

The feedback mechanism helps users understand basic password construction requirements.

### Important Security Disclaimer

This application is an educational password evaluation tool, not a professional password auditing or security verification system.

It does not currently evaluate:

- Password entropy.
- Password predictability.
- Dictionary-based passwords.
- Common password patterns.
- Reused passwords.
- Passwords exposed in known data breaches.

A result of "Strong Password" only means that all five implemented rules were satisfied. It does not guarantee resistance against brute-force, dictionary, credential-stuffing, or other attacks.

Avoid entering real account passwords into demonstration applications.

---

##  Testing and Validation

The following test cases are recommended for validating the password evaluation logic.

| Test Case | Input | Expected Classification |
|---|---|---|
| TC01 | Empty password | Weak |
| TC02 | `hello` | Weak |
| TC03 | `hello123` | Medium |
| TC04 | `Hello123` | Medium |
| TC05 | `Hello@123` | Strong |
| TC06 | `HELLO123` | Medium |
| TC07 | `hello@123` | Medium |
| TC08 | `Hello@` | Medium |

These are proposed test cases based on the implemented scoring rules, not verified automated test results.

### Testing Areas

- Password length validation.
- Uppercase and lowercase character detection.
- Numeric character validation.
- Supported special character detection.
- Correct score calculation.
- Correct strength classification.
- Progress bar updates.
- Missing requirement feedback.
- JavaFX button event handling.

---

##  Current Limitations

Although the application demonstrates basic password evaluation, several limitations remain.

### 1. Limited Special Character Support

Only five special characters are currently recognized:

`@ # $ % !`

Other common special characters are not included.

### 2. Basic Length Requirement

The application checks only whether the password contains at least eight characters.

It does not provide additional length-based scoring.

### 3. No Entropy Calculation

The application does not estimate password entropy or analyze the size of the possible password search space.

### 4. No Common Password Detection

The current implementation does not identify commonly used passwords or predictable combinations.

### 5. No Breached Password Detection

The application does not check whether a password has appeared in publicly known data breaches.

### 6. Basic Scoring Model

The application uses a simple five-point scoring model. It does not consider contextual information, password reuse, or attacker guessing patterns.

### 7. No Automated Test Implementation

The current repository does not contain implemented automated unit tests for the password evaluation method.

---

##  Future Enhancements

Several improvements could make this application more advanced.

### Password Evaluation Improvements

- Support a broader range of special characters.
- Introduce password entropy estimation.
- Detect common and predictable passwords.
- Add checks for repeated character patterns.
- Introduce more detailed password quality feedback.

### Security Improvements

- Integrate privacy-preserving breached-password checking.
- Avoid transmitting actual passwords to external services.
- Improve password handling and data privacy.
- Provide security recommendations based on evaluation results.

### GUI Improvements

- Add a show/hide password option.
- Improve interface responsiveness.
- Add more detailed evaluation feedback.
- Introduce visual indicators for individual requirements.
- Improve accessibility and user experience.

### Software Engineering Improvements

- Separate password validation logic from GUI code.
- Introduce unit testing using JUnit.
- Improve error handling.
- Organize the application into separate packages.
- Add automated build and test workflows.

---

##  Learning Outcomes

This project provided practical experience in both software development and fundamental cybersecurity concepts.

### Java Programming

- Java application development.
- Conditional statements.
- Boolean expressions.
- String manipulation.
- Regular expressions.
- Method implementation.

### JavaFX Development

- Creating desktop graphical interfaces.
- Using JavaFX controls.
- Managing button events.
- Working with layout containers.
- Updating UI components dynamically.

### Cybersecurity Concepts

- Password complexity requirements.
- Password length and character diversity.
- Basic password strength evaluation.
- Password security awareness.
- Understanding limitations of rule-based password checkers.

### Development Tools

- Maven project configuration.
- CSS-based interface customization.
- Git version control.
- GitHub repository management.

---

##  Author

**Sethmi Ambepitiya**

Information Technology Undergraduate | Cybersecurity Enthusiast

- GitHub: [HAsethmi](https://github.com/HAsethmi)

---

## 📄 License

This project is shared for educational and learning purposes. No separate open-source license has currently been specified.

---

⭐ If you find this project useful, feel free to explore the source code and learn about basic password security evaluation.
