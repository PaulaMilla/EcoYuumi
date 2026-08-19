
-- CREACIÓN DE TABLAS

CREATE TABLE torneo(
    id_torneo INT PRIMARY KEY, 
    name VARCHAR(50), 
    start_date DATE, 
    finish_date DATE, 
    status VARCHAR(20)
);

CREATE TABLE equipo(
    id_equipo INT PRIMARY KEY,
    name VARCHAR(20), 
    tag VARCHAR(5), 
    logo_url VARCHAR(100), 
    date_creation DATE
);

CREATE TABLE usuario(
    id_user INT PRIMARY KEY,
    id_equipo INT,
    username VARCHAR(20),
    email VARCHAR(50), 
    password VARCHAR(20), 
    elo_peak VARCHAR(20), 
    hs INT, 
    main_rol VARCHAR(20),
    
    FOREIGN KEY (id_equipo) REFERENCES equipo(id_equipo)
);

CREATE TABLE partida(
    id_match INT PRIMARY KEY,
    id_torneo INT,
    id_equipo_a INT,
    id_equipo_b INT,
    map VARCHAR(20), 
    points_a INT, 
    points_b INT, 
    status VARCHAR(20), 
    bracket_round VARCHAR(20),
    
    FOREIGN KEY (id_torneo) REFERENCES torneo(id_torneo),
    FOREIGN KEY (id_equipo_a) REFERENCES equipo(id_equipo),
    FOREIGN KEY (id_equipo_b) REFERENCES equipo(id_equipo)
);

-- INSERTS


INSERT INTO torneo (id_torneo, name, start_date, finish_date, status) VALUES
(1, 'Torneo Cell', '2026-08-01', '2026-08-15', 'FINALIZADO'),
(2, 'Liga Papoi', '2026-08-20', NULL, 'EN_CURSO');

INSERT INTO equipo (id_equipo, name, tag, logo_url, date_creation) VALUES
(1, 'LEV', 'CHV', 'https://mis-logos.com/chv.png', '2026-01-15'),
(2, 'KRU', 'CORS', 'https://mis-logos.com/cors.png', '2026-02-10');

INSERT INTO usuario (id_user, id_equipo, username, email, password, elo_peak, hs, main_rol) VALUES
(1, 1, 'Milla#LAS', 'milla@email.com', 'hash123', 'Ascendente 1', 38, 'DUELISTA'),
(2, 1, 'Joche#LAS', 'joche@email.com', 'hash123', 'Diamante 3', 29, 'INICIADOR'),
(3, 1, 'Player3#LAS', 'p3@email.com', 'hash123', 'Ascendente 1', 31, 'CONTROLADOR'),
(4, 1, 'Player4#LAS', 'p4@email.com', 'hash123', 'Platino 3', 25, 'CENTINELA'),
(5, 1, 'Player5#LAS', 'p5@email.com', 'hash123', 'Diamante 2', 27, 'DUELISTA');

INSERT INTO usuario (id_user, id_equipo, username, email, password, elo_peak, hs, main_rol) VALUES
(6, 2, 'Rival1#LAS', 'r1@email.com', 'hash123', 'Inmortal 1', 43, 'DUELISTA'),
(7, 2, 'Rival2#LAS', 'r2@email.com', 'hash123', 'Ascendente 3', 35, 'CONTROLADOR');

INSERT INTO partida (id_match, id_torneo, id_equipo_a, id_equipo_b, map, points_a, points_b, status, bracket_round) VALUES
(1, 1, 1, 2, 'Ascent', 13, 11, 'FINALIZADO', 'Semifinal'),
(2, 2, 1, 2, 'Bind', 8, 4, 'EN_JUEGO', 'Cuartos de final');

