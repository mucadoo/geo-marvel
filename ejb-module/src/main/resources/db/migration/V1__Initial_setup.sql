-- Create Users Table
CREATE TABLE users
(
    id            INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    username      VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    first_name    VARCHAR(255),
    last_name     VARCHAR(255)
);

-- Insert Initial Users
INSERT INTO users (username, password_hash, first_name, last_name)
VALUES ('admin', 'hashed_password', 'Admin', 'User'),
       ('john_doe', 'hashed_password_john', 'John', 'Doe'),
       ('jane_doe', 'hashed_password_jane', 'Jane', 'Doe');

-- Create Positions Table
CREATE TABLE positions
(
    id      INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    lat DOUBLE NOT NULL,
    lon DOUBLE NOT NULL,
    user_id INT,
    FOREIGN KEY (user_id) REFERENCES users (id)
);

-- Insert Initial Positions
INSERT INTO positions (lat, lon, user_id)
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
