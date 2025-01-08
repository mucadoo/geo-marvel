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
VALUES ('admin', 'hashed_password', 'Admin', 'User', 1),
       ('john_doe', 'hashed_password_john', 'John', 'Doe', 2),
       ('jane_doe', 'hashed_password_jane', 'Jane', 'Doe', 3);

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
VALUES (40.712776, -74.005974, 1),
       (34.052235, -118.243683, 2),
       (37.774929, -122.419418, 3);
