#  Dynamic Quiz Application with Selenium Automation

## Project Overview
This project demonstrates the development and automation of a Dynamic Quiz Application built using HTML, CSS, and JavaScript, and tested using Selenium WebDriver with Java.  
The quiz includes a countdown timer for each question and displays a result analysis at the end.  
The complete user flow is automated using Selenium to validate functionality and reliability.

This project was developed as part of the **Software Engineer (SE) assignment for Frugal Testing**.

---

##  Features

### Quiz Application
- Dynamic loading of quiz questions
- Countdown timer for each question
- Automatic navigation on answer selection or timer expiry
- Score calculation and result analysis
- Responsive UI
- No backend or database (client-side only)

### Automation Testing
- End-to-end automation using Selenium WebDriver
- Automatic browser driver management using WebDriverManager
- Validation of quiz flow from start to result page
- Console logging of questions and final score
- Maven-based project structure

---

## Technologies Used

| Category | Technology |
|--------|------------|
| Frontend | HTML, CSS, JavaScript |
| Automation | Selenium WebDriver |
| Language | Java |
| Build Tool | Maven |
| IDE | Visual Studio Code |
| Browser | Google Chrome |
| Driver Management | WebDriverManager |

---

## Project Structure

QuizApp/
├── frontend/
│   ├── index.html
│   ├── style.css
│   └── script.js
├── automation/
│   └── quiz-automation/
│       ├── pom.xml
│       └── src/main/java/quiz/App.java
├── screenshots/
├── recordings/
├── README.md
└── Test_Report.docx

---

##  How to Run the Quiz Application

1. Open the project folder in VS Code
2. Navigate to `frontend/index.html`
3. Open it in a browser (or use Live Server)

The quiz will load locally using a file URL.

---

## How to Run Selenium Automation

### Prerequisites
- Java 17 or later
- Maven installed
- Google Chrome browser
- Internet connection

### Steps
```bash
cd automation/quiz-automation
mvn clean install
mvn exec:java
```

### Execution Flow
- Chrome browser opens automatically
- Quiz page loads
- Start Quiz button is clicked
- Questions are answered automatically
- Result page is displayed
- Final score is printed in terminal
- Browser closes

---

## Test Scenarios Automated
- Quiz page load
- Start Quiz button
- Question and option display
- Answer selection
- Result validation

---

## Execution Proof
- Screenshots stored in `screenshots/`
- Screen recording stored in `recordings/` or shared via Drive

---

## Key Learnings
- Importance of integrating testing with development
- Handling waits and synchronization in Selenium
- Maven-based automation structure
- Quality-first engineering approach

---

##  Future Enhancements
- Add quiz categories and difficulty levels
- Implement detailed time analytics
- Convert to TestNG framework
- CI/CD pipeline integration

---

## Author
Name: Your Name  
Role: MCA (AIML) Student / Aspiring Software Engineer  
Purpose: Frugal Testing – Software Engineer Assignment

---

## Project Status
Completed and Successfully Executed 
