drop table if exists event_comment CASCADE;
drop table if exists exception_event CASCADE;
drop table if exists follower CASCADE;
drop table if exists request_event CASCADE;
drop table if exists server CASCADE;
drop table if exists sql_event CASCADE;
drop sequence if exists comment_seq;
drop sequence if exists event_seq;
drop sequence if exists follower_seq;
drop sequence if exists server_seq;
create sequence comment_seq start with 1 increment by 1;
create sequence event_seq start with 1 increment by 1;
create sequence follower_seq start with 1 increment by 1;
create sequence server_seq start with 1 increment by 1;
create table exception_event
(
    id                integer   not null,
    analysis_required boolean,
    description       varchar(255),
    duration          integer   not null,
    thread_id         varchar(10),
    time              timestamp not null,
    user_id           varchar(30),
    server_id         integer   not null,
    exception_name    varchar(255),
    occurance_class   varchar(255),
    occurance_line    integer,
    occurance_method  varchar(255),
    primary key (id)
);
create table request_event
(
    id                integer      not null,
    analysis_required boolean,
    description       varchar(255),
    duration          integer      not null,
    thread_id         varchar(10),
    time              timestamp    not null,
    user_id           varchar(30),
    server_id         integer      not null,
    method            varchar(255) not null,
    primary key (id)
);
create table server
(
    id               integer      not null,
    created_date     timestamp default current_timestamp not null,
    is_active        boolean   default true              not null,
    ip               varchar(255) not null,
    last_update_date timestamp,
    name             varchar(255) not null,
    version          bigint,
    primary key (id)
);
create table sql_event
(
    id                integer       not null,
    analysis_required boolean,
    description       varchar(255),
    duration          integer       not null,
    thread_id         varchar(10),
    time              timestamp     not null,
    user_id           varchar(30),
    server_id         integer       not null,
    sql_query         varchar(4000) not null,
    primary key (id)
);

create table follower
(
    id                integer      not null,
    server_id         integer      not null,
    subscription_date timestamp    not null,
    user_id           varchar(30)  not null,
    primary key (id)
);

create table event_comment
(
    id          integer      not null,
    content     varchar(255) not null,
    event_id    integer      not null,
    follower_id integer      not null,
    primary key (id)
);
alter table exception_event
    add constraint FK_exc_ev_server foreign key (server_id) references server;
alter table request_event
    add constraint FK_req_ev_event foreign key (server_id) references server;
alter table sql_event
    add constraint FK__sql_ev_server foreign key (server_id) references server;
alter table follower
    add constraint FK_follower_server foreign key (server_id) references server;
alter table event_comment
    add constraint FK_comment_follower foreign key (follower_id) references follower;
