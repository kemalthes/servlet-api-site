create table if not exists users
(
    uuid      uuid         default gen_random_uuid() not null
        primary key,
    name      varchar(63)                            not null,
    email     varchar(255)                           not null
        unique,
    role      varchar(31)                            not null
        constraint users_role_check
            check ((role)::text = ANY ((ARRAY ['moderator'::character varying, 'user'::character varying])::text[])),
    password  varchar(63)                            not null,
    avatarurl varchar(511) default 'https://res.cloudinary.com/dywvwfvku/image/upload/v1761394886/speaker-placeholder_h3nh2t.png'::character varying
);

alter table users
    owner to history_admin;

