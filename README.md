DigitalClassroom_Login_Automation
================================

Simple Selenium + TestNG Maven project to automate student login on:
https://digitalclassroom.com/login

Details:
- Browser: Chrome (WebDriverManager will download driver automatically)
- Username: student123
- Password: password123
- TestNG report: target/surefire-reports/index.html

How to run:
1. Unzip the project.
2. Open a terminal in the project root.
3. Run: mvn clean test

Notes:
- No screenshot capture feature included (as requested).
- If locators (id/name) on the real site differ, update src/main/java/pages/LoginPage.java accordingly.
