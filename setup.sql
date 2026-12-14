IF DB_ID('Playtime') IS NULL CREATE DATABASE Playtime;
GO
USE Playtime;
GO
IF OBJECT_ID('dbo.games','U') IS NULL
CREATE TABLE dbo.games(id INT IDENTITY PRIMARY KEY,title NVARCHAR(100) NOT NULL,developer NVARCHAR(100),price DECIMAL(10,2) NOT NULL DEFAULT 0,hoursPlayed INT NOT NULL DEFAULT 0);
GO
IF COL_LENGTH('dbo.games','price') IS NULL ALTER TABLE dbo.games ADD price DECIMAL(10,2) NOT NULL DEFAULT 0;
GO
IF NOT EXISTS(SELECT 1 FROM dbo.games) INSERT INTO dbo.games(title,developer,price,hoursPlayed) VALUES ('Valorant','Riot Games',0,2000),('Rust','Facepunch Studios',39.99,500);
GO
SELECT * FROM dbo.games;
