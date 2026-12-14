ALTER TABLE users
    ADD COLUMN display_name VARCHAR(100),
    ADD COLUMN modifier VARCHAR(150),
    ADD COLUMN bio TEXT,
    ADD COLUMN avatar_url VARCHAR(500),
    ADD COLUMN banner_url VARCHAR(500),
    ADD COLUMN theme_color VARCHAR(20) DEFAULT '#B9A6FF',
    ADD COLUMN is_library_private BOOLEAN DEFAULT FALSE;