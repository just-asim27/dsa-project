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

ALTER TABLE ingredients MODIFY unit VARCHAR(10) NOT NULL;
UPDATE ingredients SET unit='g' WHERE name IN ('Flour','Sugar','Butter','Chocolate','Yeast','Salt','Baking Powder','Strawberry','Blueberry');
UPDATE ingredients SET unit='ml' WHERE name IN ('Milk','Vanilla Extract');
ALTER TABLE ingredients MODIFY unit_price DECIMAL(8,4) NOT NULL;

UPDATE ingredients SET unit_price = 0.005 WHERE name='Flour';
UPDATE ingredients SET unit_price = 0.004 WHERE name='Sugar';
UPDATE ingredients SET unit_price = 0.008 WHERE name='Butter';
UPDATE ingredients SET unit_price = 0.01  WHERE name='Chocolate';
UPDATE ingredients SET unit_price = 0.006 WHERE name='Strawberry';
UPDATE ingredients SET unit_price = 0.007 WHERE name='Blueberry';

UPDATE ingredients SET unit_price = 0.003 WHERE name='Milk';

UPDATE ingredients SET unit_price = 0.2  WHERE name='Yeast';
UPDATE ingredients SET unit_price = 0.05 WHERE name='Salt';
UPDATE ingredients SET unit_price = 1.0  WHERE name='Vanilla Extract';
UPDATE ingredients SET unit_price = 0.10 WHERE name='Baking Powder';

CREATE TABLE recipes (
    recipe_id INT AUTO_INCREMENT PRIMARY KEY,
    recipe_name VARCHAR(50) NOT NULL,
    description VARCHAR(255)
);

CREATE TABLE recipe_ingredients (
    recipe_id INT,
    ingredient_id INT,
    required_quantity DECIMAL(8,2) NOT NULL,
    
    PRIMARY KEY (recipe_id, ingredient_id),
    FOREIGN KEY (recipe_id) REFERENCES recipes(recipe_id)
        ON DELETE CASCADE,
    FOREIGN KEY (ingredient_id) REFERENCES ingredients(ingredient_id)
        ON DELETE CASCADE
);