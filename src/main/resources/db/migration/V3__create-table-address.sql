CREATE TABLE address (
    id UUID DEFAULT  gen_random_uuid() PRIMARY KEY ,
    city VARCHAR(255) NOT NULL ,
    uf VARCHAR(2) NOT NULL ,
    event_id uuid,
    FOREIGN KEY  (event_id) REFERENCES event(id) ON DELETE  CASCADE
);