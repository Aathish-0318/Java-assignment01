/*Assignment 1: Short Answers
What is Backend?
  Backend is the server-side part of an application that handles logic, database, and server operations.

What is Java?
  Java is a high-level, object-oriented programming language used to build platform-independent applications.

Why Java is platform independent?
  Java programs run on JVM, so the same bytecode can run on any operating system.

Difference between JDK, JRE, and JVM.
  JDK: Used to develop Java programs (includes JRE + tools).
  JRE: Used to run Java programs.
  JVM: Executes Java bytecode.

What is JVM?
  JVM (Java Virtual Machine) converts bytecode into machine code and runs it.

What is bytecode?
  Bytecode is the intermediate code generated after compiling a Java program.

What is a variable?
  A variable is a container used to store data values.

Why do we need data types?
  Data types define the type and size of data a variable can store.

What is strongly typed language?
  A strongly typed language strictly enforces data type rules.

What is type casting?
  Type casting is converting one data type into another.
*/

/*Assignment 2: Explain with Example
Explain Java execution flow.
   Write Java source code (.java)
    Compile using javac → creates bytecode (.class)
    JVM loads the class
    JVM executes bytecode line by line */
//example
  class Main {
    public static void main(String[] args) {
        System.out.println("Hello Java");
    }
}

/*Explain implicit type casting.
  Implicit Type Casting:
    Automatic conversion
    Happens from smaller → larger data type*/
 //example
  int a = 10;
double b = a;
System.out.println(b);

/*Explain explicit type casting.
  Explicit Type Casting:
    Manual conversion
    Happens from larger → smaller data type
    Data loss may occur*/
  //example
  double a = 10.5;
int b = (int) a;
System.out.println(b);

/*Difference between primitive and non-primitive data types.
  Primitive Data Types     	Non-Primitive Data Types
Store single value	         Store multiple values
Fixed size                    	Dynamic size
Faster	                    Slower than primitive
Examples: int, float      	Examples: String, Array, Class*/


/*Difference between if-else and switch-case.
if-else	                         switch-case
Used for conditions	          Used for fixed values
Can use ranges                	Cannot use ranges
Slower for many conditions	   Faster for many cases
Supports all data types	        Supports int, char, String */ 
//Example (if-else):
int marks = 85;
if(marks >= 50)
    System.out.println("Pass");
else
    System.out.println("Fail");
//Example (switch-case):
int day = 1;
switch(day) {
    case 1: System.out.println("Monday"); break;
    case 2: System.out.println("Tuesday"); break;
}


/*Assignment 3: Hello World Variations
    Print your name.
    Print your college name.
    Print:Java Backend Developer TechMonks*/
    class Main {
    public static void main(String[] args) {

        // Print your name
        System.out.println("Aathishwaran.J");

        // Print your college name
        System.out.println("P.A.college of engineering and technology");

        // Print required output
        System.out.println("Java Backend Developer");
        System.out.println("TechMonks");
    }
}


/*Assignment 4: Variables & Data Types
Create variables for:
Name,Age,Salary,Percentage,IsWorking
Print all values.*/
class Main {
    public static void main(String[] args) {

        String name = "Aathish";
        int age = 22;
        double salary = 25000.50;
        float percentage = 85.5f;
        boolean isWorking = true;

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Percentage: " + percentage);
        System.out.println("Is Working: " + isWorking);
    }
}


/*Assignment 5: Choose Correct Data Type
Declare variables for:
Mobile number
Bank balance
Grade
Student count
Is student present?
Explain why you chose that data type.*/
Mobile Number:
Data Type: long
Reason:Mobile numbers are large numeric values, so long is suitable.
//example
long mobileNumber = 9876543210L;

Bank Balance:
Data Type: double
Reason:Bank balance can contain decimal values.
//example
double bankBalance = 15000.75;

Grade:
Data Type: char
Reason:Grade is a single character like A, B, or C.
//example
char grade = 'A';

Student Count:
Data Type: int
Reason:Student count is a whole number without decimals.
//example
int studentCount = 60;

Is Student Present:
Data Type: boolean
Reason:It has only two values: true or false
//example
boolean isStudentPresent = true;


/*Assignment 6: Operator Practice
Add two numbers
Find remainder
Compare two numbers
Check eligibility using logical operators*/
//example
class Main {
    public static void main(String[] args) {

        // Add two numbers
        int a = 10;
        int b = 5;
        int sum = a + b;
        System.out.println("Sum: " + sum);

        // Find remainder
        int remainder = a % b;
        System.out.println("Remainder: " + remainder);

        // Compare two numbers
        System.out.println("a is greater than b: " + (a > b));
        System.out.println("a is equal to b: " + (a == b));

        // Check eligibility using logical operators
        int age = 20;
        boolean hasID = true;

        if (age >= 18 && hasID) {
            System.out.println("Eligible");
        } else {
            System.out.println("Not Eligible");
        }
    }
}

/*Assignment 7: Type Casting Practice
Convert int → double
Convert double → int
Show data loss example
Fix integer division issue*/
//example
class Main {
    public static void main(String[] args) {

        // Convert int → double (Implicit casting)
        int a = 10;
        double b = a;
        System.out.println("Int to Double: " + b);

        // Convert double → int (Explicit casting)
        double x = 10.75;
        int y = (int) x;
        System.out.println("Double to Int: " + y);

        // Data loss example
        double value = 25.99;
        int result = (int) value;
        System.out.println("Data Loss Example: " + result);

        // Fix integer division issue
        int num1 = 5;
        int num2 = 2;

        double division = (double) num1 / num2;
        System.out.println("Correct Division: " + division);
    }
}


/*Assignment 8: Ternary Programs
Check even or odd
Check pass or fail
Find maximum of two numbers
Apply discount logic */
//codes
Check Even or Odd:
  int num = 7;
  String result = (num % 2 == 0) ? "Even" : "Odd";
  System.out.println(result);

Check Pass or Fail:
  int marks = 45;
  String result = (marks >= 40) ? "Pass" : "Fail";
  System.out.println(result);

Find Maximum of Two Numbers:
  int a = 10, b = 20;
  int max = (a > b) ? a : b;
  System.out.println(max);

Apply Discount Logic:
  double amount = 1500;
  double finalAmount = (amount >= 1000) ? amount * 0.9 : amount;
  System.out.println(finalAmount);


 /* Assignment 9: Ternary vs if-else
Write pass/fail program using if-else
Rewrite same program using ternary
Which one is more readable? Why? */
Pass/Fail using if-else:
  int marks = 45;
  if (marks >= 40) {
      System.out.println("Pass");
  } else {
      System.out.println("Fail");
  }

Same program using ternary operator:
  int marks = 45;
  String result = (marks >= 40) ? "Pass" : "Fail";
  System.out.println(result);

Which one is more readable? Why?
  Use if-else for clarity and logic
  Use ternary for short, simple decisions


 /* Assignment 10: if–else Programs
Check eligible to vote
Check positive or negative number
Check largest of three numbers
Login validation program*/
Check Eligible to Vote:
  int age = 20;
  if (age >= 18) {
      System.out.println("Eligible to Vote");
  } else {
      System.out.println("Not Eligible to Vote");
  }

  Check Positive or Negative Number:
    int num = -5;
    if (num > 0) {
        System.out.println("Positive Number");
    } else if (num < 0) {
        System.out.println("Negative Number");
    } else {
        System.out.println("Zero");
    }

Check Largest of Three Numbers:
      int a = 10, b = 25, c = 15;

      if (a >= b && a >= c) {
          System.out.println("A is the largest");
      } else if (b >= a && b >= c) {
          System.out.println("B is the largest");
      } else {
          System.out.println("C is the largest");
      }


Login Validation Program:

    String username = "admin";
    String password = "1234";

    if (username.equals("admin") && password.equals("1234")) {
        System.out.println("Login Successful");
    } else {
        System.out.println("Invalid Credentials");
    }


/*Assignment 11: else-if Ladder
Grade system
Electricity bill calculation
Student result classification */
Grade System:
  int marks = 85;

  if (marks >= 90) {
      System.out.println("Grade A");
  } else if (marks >= 75) {
      System.out.println("Grade B");
  } else if (marks >= 60) {
      System.out.println("Grade C");
  } else if (marks >= 40) {
      System.out.println("Grade D");
  } else {
      System.out.println("Fail");
  }

  Electricity Bill Calculation:
    0–100 units → ₹1/unit
    101–200 units → ₹2/unit
    Above 200 units → ₹3/unit

    int units = 250;
    double bill;

    if (units <= 100) {
        bill = units * 1;
    } else if (units <= 200) {
        bill = (100 * 1) + (units - 100) * 2;
    } else {
        bill = (100 * 1) + (100 * 2) + (units - 200) * 3;
    }

    System.out.println("Electricity Bill = ₹" + bill);


Student Result Classification:
  int percentage = 72;

if (percentage >= 75) {
    System.out.println("Distinction");
} else if (percentage >= 60) {
    System.out.println("First Class");
} else if (percentage >= 50) {
    System.out.println("Second Class");
} else if (percentage >= 40) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}


/*Assignment 12: Switch Case
Day number → Day name
Simple calculator
Menu-driven program*/
Day Number → Day Name:
  int day = 3;

  switch (day) {
      case 1: System.out.println("Monday"); break;
      case 2: System.out.println("Tuesday"); break;
      case 3: System.out.println("Wednesday"); break;
      case 4: System.out.println("Thursday"); break;
      case 5: System.out.println("Friday"); break;
      case 6: System.out.println("Saturday"); break;
      case 7: System.out.println("Sunday"); break;
      default: System.out.println("Invalid Day Number");
}

Simple Calculator (Switch Case):
  int a = 10, b = 5;
  char op = '+';

  switch (op) {
      case '+': System.out.println(a + b); break;
      case '-': System.out.println(a - b); break;
      case '*': System.out.println(a * b); break;
      case '/': System.out.println(a / b); break;
      default: System.out.println("Invalid Operator");
}

Menu-Driven Program:
  int choice = 2;
  int x = 20, y = 10;

  switch (choice) {
      case 1:
          System.out.println("Addition = " + (x + y));
          break;
      case 2:
          System.out.println("Subtraction = " + (x - y));
          break;
      case 3:
          System.out.println("Multiplication = " + (x * y));
          break;
      case 4:
          System.out.println("Division = " + (x / y));
          break;
      default:
          System.out.println("Invalid Choice");
  }


/*Assignment 13: for Loop
Print numbers 1 to 10
Print even numbers
Multiplication table
Sum of first 10 numbers*/
Print Numbers 1 to 10:
  for (int i = 1; i <= 10; i++) {
    System.out.println(i);
}

Print Even Numbers (1 to 10):
  for (int i = 1; i <= 10; i++) {
    if (i % 2 == 0) {
        System.out.println(i);
    }
}

Multiplication Table (Example: 5):
  int num = 5;

  for (int i = 1; i <= 10; i++) {
      System.out.println(num + " x " + i + " = " + (num * i));
  }

  Sum of First 10 Numbers:
    int sum = 0;

    for (int i = 1; i <= 10; i++) {
        sum = sum + i;
    }
    System.out.println("Sum = " + sum);


/*Assignment 14: while Loop
Countdown program
Reverse a number
Sum of digits*/
Countdown Program:
  int num = 10;

  while (num >= 1) {
      System.out.println(num);
      num--;
  }

Reverse a Number:
  int num = 1234;
  int rev = 0;

  while (num != 0) {
      int digit = num % 10;
      rev = rev * 10 + digit;
      num = num / 10;
  }
  System.out.println("Reversed Number = " + rev);

Sum of Digits:
  int num = 456;
  int sum = 0;

  while (num != 0) {
      int digit = num % 10;
      sum = sum + digit;
      num = num / 10;
  }
  System.out.println("Sum of Digits = " + sum);


/*Assignment 15: do-while Loop
ATM PIN retry system
Menu-driven loop
Login attempt system*/
ATM PIN Retry System:
  int pin = 1234;
  int enteredPin;
  int attempts = 0;

  do {
      enteredPin = 1234; // assume user input
      attempts++;

      if (enteredPin == pin) {
          System.out.println("PIN Correct. Access Granted");
          break;
      } else {
          System.out.println("Wrong PIN");
      }
  } while (attempts < 3);

Menu-Driven Loop:
  int choice;

  do {
      choice = 1; // assume user input

      System.out.println("1. Say Hello");
      System.out.println("2. Say Bye");
      System.out.println("3. Exit");

      switch (choice) {
          case 1:
              System.out.println("Hello!");
              break;
          case 2:
              System.out.println("Bye!");
              break;
          case 3:
              System.out.println("Exit");
              break;
          default:
              System.out.println("Invalid Choice");
      }
  } while (choice != 3);

Login Attempt System:
   String username = "admin";
    String password = "1234";
    String u, p;
    int count = 0;

    do {
        u = "admin";   // assume input
        p = "1234";    // assume input
        count++;

        if (u.equals(username) && p.equals(password)) {
            System.out.println("Login Successful");
            break;
        } else {
            System.out.println("Login Failed");
        }
    } while (count < 3);

/*Assignment 16: Debug the Code
Find and fix errors:
int age = "20";
double salary = 25000;
char grade = "A";
boolean status = "true";*/
Errors & Fixes:
int age = "20";
Error: int cannot store a String
fix:int age = 20;


/*Assignment 17: Explain Like a Teacher
Why Java is strongly typed?
Why main() is static?
Difference between break and continue
for vs while vs do-while*/
Why Java is Strongly Typed?
  Java is called strongly typed because every variable must have a data type, and 
  Java strictly checks type compatibility.

Why main() is static?
    The main() method is static because:
    JVM needs to call main() without creating an object
    Static methods belong to the class, not objects

for vs while vs do-while:
  for Loop Used when number of iterations is known
  while Loop Used when iterations are not fixed
  do-while Loop Executes at least once, even if condition is false




































 


 

