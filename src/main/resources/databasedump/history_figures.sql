create table if not exists history_figures
(
    id          serial
        primary key,
    name        varchar(63) not null,
    born        integer     not null,
    died        integer     not null,
    description text        not null,
    avatarurl   varchar(511) default 'https://res.cloudinary.com/dywvwfvku/image/upload/v1761394886/speaker-placeholder_h3nh2t.png'::character varying
);

alter table history_figures
    owner to history_admin;

