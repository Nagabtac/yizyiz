CREATE TABLE IF NOT EXISTS tasks (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    completed BOOLEAN DEFAULT FALSE
);

CREATE INDEX idx_tasks_title ON tasks(title);

INSERT INTO tasks (title, description, completed) VALUES
    ('Sleep', 'This is for my lazy ahh', FALSE),
    ('Cycling', 'this is a sport activity', FALSE);