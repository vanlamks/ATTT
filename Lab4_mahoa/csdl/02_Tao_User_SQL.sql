-- Bài thực hành chỉ dùng tài khoản trên máy riêng của sinh viên.
-- Mật khẩu lab: LabUser@2026 - chỉ dùng trên máy cá nhân; nếu đổi thì gõ đúng mật khẩu mới trên form kết nối.
USE master;
GO
IF NOT EXISTS (SELECT 1 FROM sys.server_principals WHERE name=N'lab4_user')
BEGIN
    CREATE LOGIN lab4_user WITH PASSWORD=N'LabUser@2026', CHECK_POLICY=ON;
END;
GO
USE LAB4_DHSocket;
GO
IF NOT EXISTS (SELECT 1 FROM sys.database_principals WHERE name=N'lab4_user')
BEGIN
    CREATE USER lab4_user FOR LOGIN lab4_user;
END;
GO
GRANT SELECT, INSERT ON dbo.EventHistory TO lab4_user;
GO
