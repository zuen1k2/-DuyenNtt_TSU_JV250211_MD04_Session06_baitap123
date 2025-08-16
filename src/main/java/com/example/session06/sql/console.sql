create database login;
use login;
create table customer (
                          customer_id bigint auto_increment primary key  ,
                          username varchar(100) not null,
                          password varchar(100) not null,
                          phone varchar(30) not null,
                          address varchar(100) not null,
                          gender varchar(30) not null ,
                          email varchar(100) not null ,
                          role enum ('ADMIN','USER') not null
);
INSERT INTO customer ( username,password, phone, address, gender, email, role)
VALUES ('admin','999999','0123456789','Tokyo','Male','admin@gmail.com','ADMIN'),
       ('user1', '123456', '0987654321', 'Osaka', 'Female', 'user1@example.com', 'USER');
CREATE PROCEDURE login(IN p_username VARCHAR(100), IN p_password VARCHAR(100))
BEGIN
SELECT *
FROM customer
WHERE username = p_username
  AND password = p_password;
END;

create table movies (
                        id bigint auto_increment primary key ,
                        title varchar(255) not null,
                        director varchar(255) not null ,
                        genre varchar(100) not null ,
                        description TEXT,
                        duration int not null ,
                        language varchar(50) not null
);
INSERT INTO movies (id, title, director, genre, duration, language)
VALUES
    (1, 'Inception', 'Christopher Nolan', 'Khoa học viễn tưởng', 148, 'Tiếng Anh'),
    (2, 'Your Name', 'Makoto Shinkai', 'Hoạt hình', 112, 'Tiếng Nhật'),
    (3, 'Parasite', 'Bong Joon-ho', 'Kịch tính', 132, 'Tiếng Hàn');


DELIMITER //
create procedure find_all_movie()
begin
select * from movies;
end //
DELIMITER ;

DELIMITER //
create procedure AddMovie(
    IN title_in varchar(100),
    IN director_in varchar(100),
    IN genre_in varchar(50),
    IN description_in TEXT,
    IN duration_in INT,
    IN language_in VARCHAR(50)
)
begin
INSERT INTO movies ( title, director, genre, description, duration, language)
VALUES (title_in,director_in,genre_in,description_in,duration_in,language_in) ;
end //
DELIMITER ;

DELIMITER //
create procedure find_movie_by_id(IN id_in bigint)
begin
select *from movies where id = id_in;
end //
DELIMITER ;

DELIMITER //
create procedure Update_movie (
    id_in bigint,
    title_in varchar(100),
    director_in VARCHAR(100),
    genre_in VARCHAR(50),
    description_in TEXT,
    duration_in INT,
    language_in VARCHAR(50)
)
begin
update movies
set title = title_in,
    director = director_in,
    genre = genre_in,
    description = description_in,
    duration = duration_in,
    language = language_in
where id = id_in;
end //
DELIMITER ;

DELIMITER //
create procedure delete_movie(id_in bigint)
begin
delete from movies where id = id_in;
end //
DELIMITER ;
