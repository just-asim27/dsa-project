CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL,
    revenue DECIMAL(10,2) NOT NULL DEFAULT 100.0 
);

CREATE TABLE inventories (
    inventory_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT UNIQUE,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
        ON DELETE CASCADE
);

CREATE TABLE ingredients (
    ingredient_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    unit VARCHAR(20) NOT NULL,
    unit_price DECIMAL(6,2) NOT NULL
);

CREATE TABLE inventory_ingredients (
    inventory_id INT,
    ingredient_id INT,
    quantity DECIMAL(8,2) NOT NULL,

    PRIMARY KEY (inventory_id, ingredient_id),

    FOREIGN KEY (inventory_id) REFERENCES inventories(inventory_id)
        ON DELETE CASCADE,

    FOREIGN KEY (ingredient_id) REFERENCES ingredients(ingredient_id)
        ON DELETE CASCADE
);

INSERT INTO ingredients (name, unit, unit_price) VALUES
('Flour', 'kg', 5),
('Sugar', 'kg', 4),
('Butter', 'kg', 8),
('Eggs', 'piece', 0.5),
('Milk', 'liter', 3),
('Chocolate', 'kg', 10),
('Yeast', 'g', 0.2),
('Salt', 'g', 0.05),
('Vanilla Extract', 'ml', 1),
('Baking Powder', 'g', 0.1),
('Strawberry', 'kg', 6),
('Blueberry', 'kg', 7);
