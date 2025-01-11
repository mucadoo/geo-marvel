-- Create Users Table
CREATE TABLE "USER"
(
    ID                  INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    USERNAME            VARCHAR(255) NOT NULL UNIQUE,
    PASSWORD_HASH       VARCHAR(255) NOT NULL,
    FIRST_NAME          VARCHAR(255),
    LAST_NAME           VARCHAR(255),
    MARVEL_CHARACTER_ID INT
);

-- Insert Initial Users
INSERT INTO "USER" (USERNAME, PASSWORD_HASH, FIRST_NAME, LAST_NAME, MARVEL_CHARACTER_ID)
VALUES ('admin', 'hashed_password', 'Admin', 'User', 1009368),
       ('john_doe', 'hashed_password_john', 'John', 'Doe', 1009220),
       ('jane_doe', 'hashed_password_jane', 'Jane', 'Doe', 1009610);

-- Create Positions Table
CREATE TABLE POSITION
(
    ID      INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    LATITUDE DOUBLE NOT NULL,
    LONGITUDE DOUBLE NOT NULL,
    USER_ID INT,
    FOREIGN KEY (USER_ID) REFERENCES "USER" (ID)
);

-- Insert Initial Positions
INSERT INTO POSITION (LATITUDE, LONGITUDE, USER_ID)
VALUES (40.712776, -74.005974, 1),  -- New York City, USA
       (-23.550520, -46.633308, 2), -- São Paulo, Brazil
       (48.856613, 2.352222, 3),    -- Paris, France
       (30.044420, 31.235712, 1),   -- Cairo, Egypt
       (35.689487, 139.691711, 2); -- Tokyo, Japan
