CREATE TABLE IF NOT EXISTS clothes (
    id INTEGER GENERATED ALWAYS AS IDENTITY,
    type VARCHAR(50) NOT NULL,
    brand VARCHAR(100) NOT NULL,
    material VARCHAR(100) NOT NULL,
    size VARCHAR(10) NOT NULL,
    price NUMERIC(15, 2) NOT NULL,
    quantity INTEGER NOT NULL,

    -- Поля підкласу Pants
    length NUMERIC(15, 2),
    fit VARCHAR(50),

    -- Поля підкласу Shirts
    sleeve_type VARCHAR(50),
    has_collar BOOLEAN,

    -- Поля підкласу Dress
    waist_circumference NUMERIC(15, 2),
    dress_color VARCHAR(50),
    hip_circumference NUMERIC(15, 2),
    chest_circumference NUMERIC(15, 2),

    -- Поля підкласу Jacket
    jacket_type VARCHAR(50),
    has_cuff BOOLEAN,

    CONSTRAINT pk_clothes PRIMARY KEY (id),
    CONSTRAINT ch_clothes_type CHECK (UPPER(type) IN ('CLOTHES', 'PANTS', 'SHIRTS', 'DRESS', 'JACKET')),
    CONSTRAINT ch_clothes_brand CHECK (LENGTH(TRIM(brand)) > 0),
    CONSTRAINT ch_clothes_material CHECK (LENGTH(TRIM(material)) > 0),
    CONSTRAINT ch_clothes_size CHECK (UPPER(size) IN ('XS', 'S', 'M', 'L', 'XL', 'XXL')),
    CONSTRAINT ch_clothes_price CHECK (price >= 0),
    CONSTRAINT ch_clothes_quantity CHECK (quantity >= 0),
    CONSTRAINT ch_clothes_length CHECK (length > 0),
    CONSTRAINT ch_clothes_fit CHECK (LENGTH(TRIM(fit)) > 0),
    CONSTRAINT ch_clothes_sleeve_type CHECK (LENGTH(TRIM(sleeve_type)) > 0),
    CONSTRAINT ch_clothes_waist CHECK (waist_circumference > 0),
    CONSTRAINT ch_clothes_dress_color CHECK (LENGTH(TRIM(dress_color)) > 0),
    CONSTRAINT ch_clothes_hip CHECK (hip_circumference > 0),
    CONSTRAINT ch_clothes_chest CHECK (chest_circumference > 0),
    CONSTRAINT ch_clothes_jacket_type CHECK (LENGTH(TRIM(jacket_type)) > 0)
);