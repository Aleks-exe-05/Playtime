1. Open setup.sql in SSMS and Execute.
2. Download Microsoft JDBC Driver 12.6 for SQL Server from https://learn.microsoft.com/sql/connect/jdbc/download-microsoft-jdbc-driver-for-sql-server
3. Extract mssql-jdbc-12.6.x.jre11.jar into lib and matching x64 mssql-jdbc_auth DLL into lib (for 64-bit JDK 21).
4. In SQL Server Configuration Manager enable TCP/IP for SQLEXPRESS, restart SQL Server (SQLEXPRESS), and start SQL Server Browser for named-instance discovery.
5. Open Playtime folder in VS Code. Run using run.bat (or configure Java VM argument -Djava.library.path=lib).
Sample data are illustrative. Local database connectivity must be tested on your PC.
