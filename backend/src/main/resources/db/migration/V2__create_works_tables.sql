CREATE TABLE type_works (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

INSERT INTO type_works (name) VALUES
    ('Anime'),
    ('Mangá'),
    ('Manhwa'),
    ('Novel'),
    ('Série'),
    ('Filme'),
    ('Livro');

CREATE TABLE works (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    type_work_id BIGINT NOT NULL REFERENCES type_works(id),
    title VARCHAR(255) NOT NULL,
    description TEXT,
    cover_url VARCHAR(500),
    note TEXT,
    current_progress INTEGER DEFAULT 0,
    total_progress INTEGER,
    status VARCHAR(30) NOT NULL DEFAULT 'PLAN_TO_START',
    work_status VARCHAR(30),
    rating DOUBLE PRECISION,
    favorite BOOLEAN DEFAULT FALSE,
    is_private BOOLEAN DEFAULT FALSE,
    started_at DATE,
    finished_at DATE,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);