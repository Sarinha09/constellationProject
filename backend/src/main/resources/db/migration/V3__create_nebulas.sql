CREATE TABLE nebulas (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    color VARCHAR(20),
    cover_url VARCHAR(500),
    is_private BOOLEAN DEFAULT FALSE,
    show_on_profile BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE nebula_works (
    nebula_id BIGINT NOT NULL REFERENCES nebulas(id) ON DELETE CASCADE,
    work_id BIGINT NOT NULL REFERENCES works(id) ON DELETE CASCADE,
    PRIMARY KEY (nebula_id, work_id)
);