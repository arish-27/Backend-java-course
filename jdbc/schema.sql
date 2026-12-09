CREATE TABLE student (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    mark INT,
    city VARCHAR(30)
);

DELIMITER //

CREATE PROCEDURE insertStudent(IN p_id INT, IN p_name VARCHAR(50), IN p_mark INT, IN p_city VARCHAR(30))
BEGIN
    INSERT INTO student VALUES (p_id, p_name, p_mark, p_city);
END //

CREATE PROCEDURE updateStudentMark(IN p_id INT, IN p_mark INT)
BEGIN
    UPDATE student SET mark = p_mark WHERE id = p_id;
END //

CREATE PROCEDURE deleteStudent(IN p_id INT)
BEGIN
    DELETE FROM student WHERE id = p_id;
END //

CREATE PROCEDURE getStudentDetails(IN p_id INT)
BEGIN
    SELECT * FROM student WHERE id = p_id;
END //

CREATE PROCEDURE getStudentMark(IN p_id INT, OUT p_mark INT)
BEGIN
    SELECT mark INTO p_mark FROM student WHERE id = p_id;
END //

DELIMITER ;
