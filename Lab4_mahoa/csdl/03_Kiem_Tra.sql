USE LAB4_DHSocket;
GO
SELECT TOP (20) id, event_time, actor, action_name, result_status
FROM dbo.EventHistory ORDER BY id DESC;
GO
SELECT COUNT_BIG(*) AS TotalEvents FROM dbo.EventHistory;
GO
