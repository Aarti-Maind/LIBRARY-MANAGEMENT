
CREATE DATABASE IF NOT EXISTS lm_db;
USE lm_db;

-- STUDENT TABLE
CREATE TABLE IF NOT EXISTS student (
                                       std_id INT AUTO_INCREMENT PRIMARY KEY,
                                       name VARCHAR(100),
                                       age INT,
                                       department VARCHAR(50),
                                       mo_no VARCHAR(15)
);

-- CARD TABLE
CREATE TABLE IF NOT EXISTS card (
                                    card_id INT AUTO_INCREMENT PRIMARY KEY,
                                    status VARCHAR(20),
                                    created_on DATETIME,
                                    updated_on DATETIME,
                                    student_std_id INT UNIQUE,
                                    CONSTRAINT fk_card_student
                                        FOREIGN KEY (student_std_id)
                                            REFERENCES student(std_id)
                                            ON DELETE CASCADE
);

-- AUTHOR TABLE
CREATE TABLE IF NOT EXISTS author (
                                      author_id INT AUTO_INCREMENT PRIMARY KEY,
                                      name VARCHAR(100),
                                      email VARCHAR(100)
);

-- BOOK TABLE
CREATE TABLE IF NOT EXISTS book (
                                    book_id INT AUTO_INCREMENT PRIMARY KEY,
                                    title VARCHAR(150),
                                    price INT,
                                    available BOOLEAN,
                                    author_author_id INT,
                                    CONSTRAINT fk_book_author
                                        FOREIGN KEY (author_author_id)
                                            REFERENCES author(author_id)
);

-- ISSUE TABLE
CREATE TABLE IF NOT EXISTS issue (
                                     issue_id INT AUTO_INCREMENT PRIMARY KEY,
                                     issue_date DATETIME,
                                     return_date DATETIME,
                                     returned BOOLEAN,
                                     student_std_id INT,
                                     book_book_id INT,
                                     CONSTRAINT fk_issue_student
                                         FOREIGN KEY (student_std_id)
                                             REFERENCES student(std_id),
                                     CONSTRAINT fk_issue_book
                                         FOREIGN KEY (book_book_id)
                                             REFERENCES book(book_id)
);

CREATE TABLE IF NOT EXISTS transactions (
                                            id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                            student_id BIGINT NOT NULL,
                                            book_id BIGINT NOT NULL,
                                            issue_date DATE NOT NULL,
                                            return_date DATE,
                                            status VARCHAR(20),
                                            fine_amount DOUBLE
);


show tables ;
