drop table if exists service cascade;
drop table if exists vehicle cascade;
drop table if exists owner cascade;

create table owner(
    id serial,
    first_name text not null,
    last_name text not null,
    tax_code text not null unique,

    constraint pk_user PRIMARY KEY (id)
);

create table vehicle(
    id serial,
    brand text not null,
    model text not null,
    license_plate text not null unique,
    owner_id integer not null,

    constraint pk_vehicle PRIMARY KEY (id),
    constraint fk_vehicle_owner foreign key (owner_id) references owner(id)
);

create table service(
    id serial,
    status text not null,
    vehicle_id integer not null,
    arrived_at timestamp default current_timestamp,
    started_at timestamp,
    finished_at timestamp,
    delivered_at timestamp,

    constraint pk_service PRIMARY KEY (id),
    constraint fk_service_vehicle foreign key (vehicle_id) references vehicle(id)
);