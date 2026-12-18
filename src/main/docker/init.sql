CREATE TABLE player (
    id INT NOT NULL AUTO_INCREMENT,
    last_name VARCHAR(50) NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    birth_date DATE NOT NULL,
    points INT NOT NULL,
    `rank` INT NOT NULL,
    PRIMARY KEY (id)
);

INSERT INTO player (last_name, first_name, birth_date, points, `rank`) VALUES
    ('Djokovic', 'Novak',  '1987-05-22', 4000, 2),
    ('Federer',  'Roger',  '1981-08-08', 3000, 3),
    ('Nadal',    'Rafael', '1986-06-03', 5000, 1),
    ('Murray',   'Andy',   '1987-05-15', 2000, 4);