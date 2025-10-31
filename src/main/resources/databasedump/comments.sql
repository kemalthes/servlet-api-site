create table if not exists comments
(
    id         serial
        primary key,
    letter     integer not null
        references letters,
    sender     uuid
                       references users
                           on delete set null,
    text       text    not null,
    created_at timestamp default CURRENT_TIMESTAMP
);

alter table comments
    owner to history_admin;

create index if not exists idx_comments_letter
    on comments (letter);

