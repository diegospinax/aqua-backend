create table persons (
    id UUID primary key not null unique,
    name VARCHAR(100) not null,
    lastname VARCHAR(100) not null,
    telephone VARCHAR(10) not null unique check ( telephone ~ '^\d{10}$' ),
    color VARCHAR(7) not null check ( color ~ '^#([a-fA-F0-9]{6}|[a-fA-F0-9]{3})$'),
    area VARCHAR(100) not null,
    is_active boolean not null default true
);