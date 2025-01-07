-- Create Users Table
CREATE TABLE user
(
    id                  INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    username            VARCHAR(255) NOT NULL UNIQUE,
    password_hash       VARCHAR(255) NOT NULL,
    first_name          VARCHAR(255),
    last_name           VARCHAR(255),
    marvel_character_id INT,
);

-- Insert Initial Users
INSERT INTO user (username, password_hash, first_name, last_name)
VALUES ('admin', 'hashed_password', 'Admin', 'User', 1),
       ('john_doe', 'hashed_password_john', 'John', 'Doe', 2),
       ('jane_doe', 'hashed_password_jane', 'Jane', 'Doe', 3);

-- Create Positions Table
CREATE TABLE position
(
    id      INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    latitude DOUBLE NOT NULL,
    longitude DOUBLE NOT NULL,
    user_id INT,
    FOREIGN KEY (user_id) REFERENCES user (id)
);

-- Insert Initial Positions
INSERT INTO position (lat, lon, user_id)
VALUES (40.712776, -74.005974, 1),
       (34.052235, -118.243683, 2),
       (37.774929, -122.419418, 3);

-- Create database user and grant privileges
CALL SYSCS_UTIL.SYSCS_CREATE_USER('${DB_USER}', '${DB_PASSWORD}');
GRANT
ALL
PRIVILEGES
TO
${DB_USER};
