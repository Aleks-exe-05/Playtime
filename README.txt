Playtime - Game Management System

Java coursework project using Swing, JDBC and Microsoft SQL Server.

How to run:

1. Open setup.sql in SSMS and execute it.
2. Download Microsoft JDBC Driver 13.6.3 for SQL Server from:
https://learn.microsoft.com/en-us/sql/connect/jdbc/download-microsoft-jdbc-driver-for-sql-server
3. Create a lib folder and place the following files inside:
   - mssql-jdbc-13.6.3.jre11.jar
   - mssql-jdbc_auth-13.6.3.x64.dll
4. Enable TCP/IP for SQLEXPRESS, restart SQL Server and start SQL Server Browser.
5. Start the application using run.bat.

Features:
- Display games
- Add new games
- Delete games
- Refresh the table

Tested with Microsoft SQL Server 2025 Express.
