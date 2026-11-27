# Quiz Application

## 1. Project Overview

The Quiz Application is a simple graphical user interface (GUI) project
developed using Java Swing and AWT. It displays multiple-choice
questions and allows users to select answers. At the end of the quiz,
the application displays the user's score.

## 2. Project Objectives

-   To create an interactive quiz using Java.
-   To understand Java Swing and AWT components.
-   To implement event handling using ActionListener.
-   To use layout managers to arrange GUI components.
-   To calculate and display the final quiz score.

## 3. Technologies Used

-   Programming Language: Java
-   GUI Framework: Java Swing
-   AWT: Abstract Window Toolkit
-   IDE: EditPlus / NetBeans / Eclipse

## 4. Features

-   Displays four multiple-choice questions.
-   Provides four options for each question.
-   Allows one answer to be selected for each question.
-   Checks the selected answer.
-   Calculates the final score.
-   Displays a quiz completion message.

## 5. GUI Components Used

-   JFrame: Creates the main application window.
-   JLabel: Displays the quiz title, question, and score.
-   JRadioButton: Allows the user to select an answer.
-   ButtonGroup: Ensures only one option is selected at a time.
-   JButton: Moves to the next question.
-   JOptionPane: Displays messages and the final score.

## 6. Concepts Used

1.  Java Swing
2.  AWT
3.  Event Handling using ActionListener
4.  BorderLayout
5.  GridLayout
6.  Arrays
7.  Conditional Statements

## 7. How to Run the Project

1.  Install Java JDK on your computer.
2.  Create a Java file named `QuizApplication.java`.
3.  Copy the Quiz Application source code into the file.
4.  Open Command Prompt in the folder containing the file.
5.  Compile the program:

``` bash
javac QuizApplication.java
```

6.  Run the application:

``` bash
java QuizApplication
```

## 8. Sample Output

The application displays a question with four answer options. After the
user answers all four questions, a completion message appears.

Example:

``` text
Quiz Completed!
Your Score: 3/4
```

The score shown depends on the answers selected by the user.

## 9. Working of the Application

1.  The user opens the Quiz Application.
2.  The first multiple-choice question is displayed.
3.  The user selects one answer.
4.  The user clicks the Next button.
5.  The application checks the selected answer.
6.  The next question is displayed.
7.  After all four questions, the final score is displayed.

## 10. Limitations

-   The application contains only four fixed questions.
-   Questions and answers are stored in arrays in the source code.
-   The score is not saved permanently.
-   There is no database connection.

## 11. Future Enhancements

-   Add more questions and different categories.
-   Add a timer for each question.
-   Store questions and scores in a database.
-   Add a restart quiz option.
-   Display correct answers after each question.

## 12. Conclusion

The Quiz Application demonstrates the use of Java Swing, AWT, event
handling, and layout managers to create an interactive graphical
application. It helps users answer multiple-choice questions and view
their final score.
