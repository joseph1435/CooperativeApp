==================================================
       COOPERATIVE / THRIFT ASSOCIATION APP
==================================================

PROJECT NAME:
Cooperative Management System (Console-based)

AUTHOR:
Joseph Betty

LANGUAGE & TOOLS:
- Java (Console Application)
- Object-Oriented Programming (OOP)
- Sublime Text (Editor)
- Command Prompt (for compilation & execution)

--------------------------------------------------
PROJECT DESCRIPTION
--------------------------------------------------
This is a console-based application designed to manage the financial activities of a cooperative or thrift association. It allows:
1. Member registration and management.
2. Recording contributions and withdrawals.
3. Viewing individual member statements.
4. Generating financial reports.
5. Viewing monthly transaction summaries.

The app demonstrates OOP principles in Java (classes, inheritance, interfaces), data validation, and file-based data persistence.

--------------------------------------------------
FEATURES
--------------------------------------------------
- Add new members (ID auto-generated).
- View all members and balances.
- Add contributions for a member.
- Make withdrawals (with balance checks).
- View and export individual member statements.
- Generate financial summary (total contributions and withdrawals).
- Monthly summary report for a specific month.
- Basic login authentication.

--------------------------------------------------
HOW TO RUN
--------------------------------------------------
1. Extract the project folder (CooperativeApp).
2. Open Command Prompt and navigate to the folder:
   D:\CooperativeApp

3. Compile all files:
   javac -cp . model/*.java service/*.java validation/*.java ui/*.java

4. Run the application:
   java ui.MainApp

--------------------------------------------------
LOGIN DETAILS
--------------------------------------------------
Username: admin
Password: 1234

--------------------------------------------------
FILES & FOLDERS
--------------------------------------------------
- model/           (Contains Member, Transaction, Contribution, Withdrawal classes)
- service/         (Contains logic for managing members, transactions, and file storage)
- validation/      (Contains input validation utilities)
- ui/              (MainApp - the console UI)
- members.txt      (Stores member data)
- transactions.txt (Stores transaction data)
- README.txt       (Project description & instructions)

--------------------------------------------------
FUTURE IMPROVEMENTS
--------------------------------------------------
- Add graphical user interface (Swing/JavaFX).
- Implement database support (e.g., MySQL).
- Add loan processing and interest calculations.
- Multi-user authentication and roles.

==================================================