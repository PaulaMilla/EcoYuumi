CREATE TABLE torneo (
    id_torneo INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    start_date DATE NOT NULL,
    finish_date DATE,
    status VARCHAR(20) NOT NULL,
    CONSTRAINT ck_torneo_status CHECK (status IN ('PLANIFICADO', 'EN_CURSO', 'FINALIZADO', 'CANCELADO'))
);

CREATE TABLE equipo (
    id_equipo INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(20) NOT NULL,
    tag VARCHAR(5) NOT NULL UNIQUE,
    logo_url VARCHAR(500),
    date_creation DATE NOT NULL
);

CREATE TABLE usuario (
    id_user INT AUTO_INCREMENT PRIMARY KEY,
    id_equipo INT,
    username VARCHAR(20) NOT NULL UNIQUE,
    email VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    elo_peak VARCHAR(20) NOT NULL,
    hs INT NOT NULL DEFAULT 0,
    main_rol VARCHAR(20) NOT NULL,
    capitan BOOLEAN NOT NULL DEFAULT FALSE,
    auth_role VARCHAR(20) NOT NULL DEFAULT 'JUGADOR',
    CONSTRAINT ck_usuario_rol CHECK (main_rol IN ('DUELISTA', 'INICIADOR', 'CONTROLADOR', 'CENTINELA')),
    CONSTRAINT ck_usuario_auth_role CHECK (auth_role IN ('ADMIN', 'JUGADOR')),
    FOREIGN KEY (id_equipo) REFERENCES equipo(id_equipo)
);

CREATE TABLE partida (
    id_match INT AUTO_INCREMENT PRIMARY KEY,
    id_torneo INT NOT NULL,
    id_equipo_a INT,
    id_equipo_b INT,
    id_ganador INT,
    id_siguiente_partida INT,
    posicion INT NOT NULL,
    map VARCHAR(20),
    points_a INT NOT NULL DEFAULT 0,
    points_b INT NOT NULL DEFAULT 0,
    status VARCHAR(20) NOT NULL,
    bracket_round VARCHAR(20) NOT NULL,
    CONSTRAINT ck_partida_status CHECK (status IN ('PROGRAMADA', 'EN_JUEGO', 'FINALIZADO', 'CANCELADA')),
    CONSTRAINT ck_partida_points CHECK (points_a >= 0 AND points_b >= 0),
    FOREIGN KEY (id_torneo) REFERENCES torneo(id_torneo),
    FOREIGN KEY (id_equipo_a) REFERENCES equipo(id_equipo),
    FOREIGN KEY (id_equipo_b) REFERENCES equipo(id_equipo),
    FOREIGN KEY (id_ganador) REFERENCES equipo(id_equipo),
    FOREIGN KEY (id_siguiente_partida) REFERENCES partida(id_match)
);

CREATE TABLE inscripcion (
    id_torneo INT NOT NULL,
    id_equipo INT NOT NULL,
    seed INT NOT NULL,
    registered_at DATE NOT NULL,
    PRIMARY KEY (id_torneo, id_equipo),
    UNIQUE (id_torneo, seed),
    FOREIGN KEY (id_torneo) REFERENCES torneo(id_torneo),
    FOREIGN KEY (id_equipo) REFERENCES equipo(id_equipo)
);

INSERT INTO torneo (name, start_date, finish_date, status) VALUES
('Torneo Cell', '2026-08-01', '2026-08-15', 'FINALIZADO'),
('Liga Papoi', '2026-08-20', NULL, 'EN_CURSO'),
('Copa Runeterra', '2026-09-05', NULL, 'EN_CURSO'),
('EcoYuumi Open', '2026-10-10', NULL, 'PLANIFICADO');

INSERT INTO equipo (name, tag, logo_url, date_creation) VALUES
('LEV', 'CHV', 'https://i.namu.wiki/i/6Qy-iIwSpkv9k3tRIjJfJ6vGD-GNngbvjMV6UpwOdzTc4oqXuCDXGPzmc4k4EtK2AMEslF7DGyMaiq1w3JWoew.webp', '2026-01-15'),
('KRU', 'CORS', 'https://store.kruesports.gg/cdn/shop/collections/Sin_titulo-1.png?v=1775742325', '2026-02-10'),
('FURIA', 'FUR', 'https://upload.wikimedia.org/wikipedia/en/a/ad/FURIA_Esports_logo.svg?utm_source=en.wikipedia.org&utm_campaign=index&utm_content=original', '2026-02-18'),
('LOUD', 'LOUD', 'https://thumb.wikimedia.org/wikipedia/commons/thumb/9/9f/LOUD_logo.svg/3840px-LOUD_logo.svg.png?utm_source=es.wikipedia.org&utm_campaign=index&utm_content=thumbnail', '2026-02-22'),
('MIBR', 'MIBR', 'https://mb.cision.com/Public/16839/3053270/b8bac933fea1ae80_org.png', '2026-03-01'),
('KRÜ Academy', 'KRA', 'https://liquipedia.net/commons/images/2/28/KR%C3%9C_SPARK_allmode.png', '2026-03-12'),
('SEN', 'SEN', 'https://thumb.wikimedia.org/wikipedia/commons/thumb/2/2e/Sentinels_logo.svg/3840px-Sentinels_logo.svg.png?utm_source=commons.wikimedia.org&utm_campaign=index&utm_content=thumbnail', '2026-03-20'),
('G2', 'G2', 'https://upload.wikimedia.org/wikipedia/en/1/12/Esports_organization_G2_Esports_logo.svg?utm_source=en.wikipedia.org&utm_campaign=index&utm_content=original', '2026-03-28');

INSERT INTO usuario (id_equipo, username, email, password, elo_peak, hs, main_rol, capitan, auth_role) VALUES
(1, 'Milla#LAS', 'milla@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Ascendente 1', 38, 'DUELISTA', TRUE, 'ADMIN'),
(1, 'Joche#LAS', 'joche@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Diamante 3', 29, 'INICIADOR', FALSE, 'JUGADOR'),
(1, 'Player3#LAS', 'p3@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Ascendente 1', 31, 'CONTROLADOR', FALSE, 'JUGADOR'),
(1, 'Player4#LAS', 'p4@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Platino 3', 25, 'CENTINELA', FALSE, 'JUGADOR'),
(1, 'Player5#LAS', 'p5@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Diamante 2', 27, 'DUELISTA', FALSE, 'JUGADOR'),
(2, 'Rival1#LAS', 'r1@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Inmortal 1', 43, 'DUELISTA', TRUE, 'JUGADOR'),
(2, 'Rival2#LAS', 'r2@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Ascendente 3', 35, 'CONTROLADOR', FALSE, 'JUGADOR'),
(2, 'Rival3#LAS', 'r3@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Ascendente 2', 33, 'INICIADOR', FALSE, 'JUGADOR'),
(2, 'Rival4#LAS', 'r4@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Diamante 3', 28, 'CENTINELA', FALSE, 'JUGADOR'),
(3, 'FuriaKing#BR', 'fk@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Inmortal 2', 46, 'DUELISTA', TRUE, 'JUGADOR'),
(3, 'Panther#BR', 'panther@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Inmortal 1', 41, 'INICIADOR', FALSE, 'JUGADOR'),
(3, 'Claw#BR', 'claw@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Ascendente 3', 36, 'CONTROLADOR', FALSE, 'JUGADOR'),
(4, 'LOUDSaadhak#BR', 'saadhak@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Radiante', 51, 'INICIADOR', TRUE, 'JUGADOR'),
(4, 'Tuyz#BR', 'tuyz@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Inmortal 3', 44, 'CONTROLADOR', FALSE, 'JUGADOR'),
(4, 'Cauanzin#BR', 'cauanzin@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Inmortal 2', 42, 'DUELISTA', FALSE, 'JUGADOR'),
(5, 'MibrStar#BR', 'mibr@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Ascendente 2', 37, 'DUELISTA', TRUE, 'JUGADOR'),
(6, 'AcademyAce#LAS', 'ace@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Ascendente 1', 34, 'DUELISTA', TRUE, 'JUGADOR'),
(7, 'Sentinel#NA', 'sentinel@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Radiante', 49, 'CENTINELA', TRUE, 'JUGADOR'),
(8, 'Rainbow#LATAM', 'rainbow@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Inmortal 1', 40, 'CONTROLADOR', TRUE, 'JUGADOR');

INSERT INTO inscripcion (id_torneo, id_equipo, seed, registered_at) VALUES
(1, 1, 1, '2026-07-20'), (1, 2, 2, '2026-07-20'),
(1, 3, 3, '2026-07-21'), (1, 4, 4, '2026-07-21'),
(2, 1, 1, '2026-08-01'), (2, 2, 2, '2026-08-01'),
(2, 3, 3, '2026-08-02'), (2, 4, 4, '2026-08-02'),
(2, 5, 5, '2026-08-03'), (2, 6, 6, '2026-08-03'),
(3, 3, 1, '2026-08-20'), (3, 4, 2, '2026-08-20'),
(3, 7, 3, '2026-08-21'), (3, 8, 4, '2026-08-21'),
(4, 1, 1, '2026-09-20'), (4, 2, 2, '2026-09-20'),
(4, 5, 3, '2026-09-21'), (4, 6, 4, '2026-09-21'),
(4, 7, 5, '2026-09-22'), (4, 8, 6, '2026-09-22');

INSERT INTO partida
    (id_torneo, id_equipo_a, id_equipo_b, id_ganador, id_siguiente_partida, posicion,
     map, points_a, points_b, status, bracket_round)
VALUES
(1, 1, 2, 1, NULL, 1, 'Ascent', 13, 11, 'FINALIZADO', 'Semifinal'),
(1, 3, 4, 3, NULL, 2, 'Haven', 13, 9, 'FINALIZADO', 'Semifinal'),
(1, 1, 3, NULL, NULL, 1, 'Bind', 0, 0, 'PROGRAMADA', 'Final'),
(2, 1, 2, NULL, NULL, 1, 'Bind', 8, 4, 'EN_JUEGO', 'Cuartos'),
(2, 3, 4, 3, NULL, 2, 'Ascent', 13, 7, 'FINALIZADO', 'Cuartos'),
(2, 5, 6, 5, NULL, 3, 'Lotus', 13, 10, 'FINALIZADO', 'Cuartos'),
(2, 3, 5, NULL, NULL, 1, 'Sunset', 0, 0, 'PROGRAMADA', 'Semifinal'),
(3, 3, 4, NULL, NULL, 1, 'Icebox', 0, 0, 'PROGRAMADA', 'Semifinal'),
(3, 7, 8, NULL, NULL, 2, 'Split', 0, 0, 'PROGRAMADA', 'Semifinal'),
(3, NULL, NULL, NULL, NULL, 1, NULL, 0, 0, 'PROGRAMADA', 'Final');

UPDATE partida SET id_siguiente_partida = 3 WHERE id_match IN (1, 2);
UPDATE partida SET id_siguiente_partida = 7 WHERE id_match IN (5, 6);
UPDATE partida SET id_siguiente_partida = 10 WHERE id_match IN (8, 9);
