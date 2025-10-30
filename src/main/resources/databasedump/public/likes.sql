create table if not exists likes
(
    letter integer not null
        references letters
            on delete cascade,
    sender uuid    not null
        references users
            on delete set null,
    primary key (letter, sender)
);

create index if not exists idx_likes_sender
    on likes (letter);

