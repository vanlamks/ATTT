
USE master;
GO
IF DB_ID(N'LAB4_DHSocket') IS NULL
BEGIN
    CREATE DATABASE LAB4_DHSocket;
END;
GO
USE LAB4_DHSocket;
GO
IF OBJECT_ID(N'dbo.EventHistory', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.EventHistory (
        id BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
        event_time DATETIME2(0) NOT NULL DEFAULT SYSDATETIME(),
        actor NVARCHAR(80) NOT NULL,
        action_name NVARCHAR(100) NOT NULL,
        result_status NVARCHAR(50) NOT NULL
    );
END;
GO
SELECT DB_NAME() AS CurrentDatabase;
SELECT name FROM sys.tables WHERE name=N'EventHistory';
GO
