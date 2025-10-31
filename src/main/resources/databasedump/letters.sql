create table if not exists letters
(
    id        serial
        primary key,
    sender    integer      not null
        references history_figures
            on delete cascade,
    recipient integer      not null
        references history_figures
            on delete cascade,
    creator   uuid
                           references users
                               on delete set null,
    title     varchar(255) not null,
    year      integer      not null,
    text      text         not null,
    checked   boolean default false
);

alter table letters
    owner to history_admin;

create index if not exists idx_letters_sender
    on letters (sender);

create index if not exists idx_letters_recipient
    on letters (recipient);

