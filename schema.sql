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

CREATE TABLE bakery_items (
    bakery_item_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255) NOT NULL
);

INSERT INTO bakery_items (name, description) VALUES
('Bread', 'Freshly baked bread made using traditional yeast-based dough'),
('Sponge Cake', 'Light and airy cake with a soft sponge texture'),
('Plain Cake', 'Soft and rich cake with a buttery flavor'),
('Chocolate Cake', 'Rich chocolate-flavored cake with a moist texture'),
('Cookies', 'Crunchy baked cookies with a buttery vanilla flavor'),
('Muffins', 'Soft and fluffy baked muffins'),
('Strawberry Muffin', 'Soft muffins baked with fresh strawberry flavor'),
('Blueberry Muffin', 'Light muffins filled with blueberries');

ALTER TABLE bakery_items
ADD COLUMN category VARCHAR(50) NOT NULL;

UPDATE bakery_items SET category='Bread & Dough Item' WHERE name='Bread';
UPDATE bakery_items SET category='Cake' WHERE name IN ('Sponge Cake','Plain Cake','Chocolate Cake');
UPDATE bakery_items SET category='Cookies & Muffins' WHERE name IN ('Cookies','Muffins');
UPDATE bakery_items SET category='Fruit-Based Bakery Item' WHERE name IN ('Strawberry Muffin','Blueberry Muffin');

ALTER TABLE bakery_items
ADD COLUMN baking_time INT NOT NULL;

UPDATE bakery_items SET baking_time = 60 WHERE name = 'Bread';
UPDATE bakery_items SET baking_time = 50 WHERE name = 'Sponge Cake';
UPDATE bakery_items SET baking_time = 55 WHERE name = 'Plain Cake';
UPDATE bakery_items SET baking_time = 58 WHERE name = 'Chocolate Cake';
UPDATE bakery_items SET baking_time = 35 WHERE name = 'Cookies';
UPDATE bakery_items SET baking_time = 40 WHERE name = 'Muffins';
UPDATE bakery_items SET baking_time = 45 WHERE name = 'Strawberry Muffin';
UPDATE bakery_items SET baking_time = 45 WHERE name = 'Blueberry Muffin';

ALTER TABLE bakery_items
ADD COLUMN selling_price DECIMAL(10,2) NOT NULL;

UPDATE bakery_items b
SET selling_price = (
    SELECT ROUND(SUM(bii.required_quantity * i.unit_price) * 1.20, 2)
    FROM bakery_item_ingredients bii
    JOIN ingredients i ON bii.ingredient_id = i.ingredient_id
    WHERE bii.bakery_item_id = b.bakery_item_id
);

CREATE TABLE bakery_item_ingredients (
    bakery_item_id INT,
    ingredient_id INT,
    required_quantity INT,

    PRIMARY KEY (bakery_item_id, ingredient_id),

    FOREIGN KEY (bakery_item_id) REFERENCES bakery_items(bakery_item_id),
    FOREIGN KEY (ingredient_id) REFERENCES ingredients(ingredient_id)
);

INSERT INTO bakery_item_ingredients VALUES
(1, 1, 500),   
(1, 5, 300),   
(1, 7, 10),    
(1, 8, 5),    
(1, 3, 50);    

INSERT INTO bakery_item_ingredients VALUES
(2, 1, 250),   
(2, 2, 200),   
(2, 4, 4),     
(2, 9, 5),     
(2, 10, 8);   

INSERT INTO bakery_item_ingredients VALUES
(3, 1, 300),   
(3, 2, 220),   
(3, 3, 180),   
(3, 4, 3),     
(3, 10, 6);    

INSERT INTO bakery_item_ingredients VALUES
(4, 1, 280),   
(4, 2, 200),   
(4, 6, 150),   
(4, 3, 150),   
(4, 4, 3);     

INSERT INTO bakery_item_ingredients VALUES
(5, 1, 200),   
(5, 3, 120),   
(5, 2, 150),   
(5, 4, 2),     
(5, 9, 4);    

INSERT INTO bakery_item_ingredients VALUES
(6, 1, 260),   
(6, 2, 180),   
(6, 5, 200),   
(6, 4, 2),     
(6, 10, 7);    

INSERT INTO bakery_item_ingredients VALUES
(7, 1, 250),   
(7, 2, 160),   
(7, 11, 120),  
(7, 5, 180),  
(7, 10, 6);   

INSERT INTO bakery_item_ingredients VALUES
(8, 1, 250),   
(8, 2, 160),   
(8, 12, 120),  
(8, 5, 180),   
(8, 10, 6);    

CREATE TABLE bakery_shop_items (
    user_id INT,
    bakery_item_id INT,
    quantity INT NOT NULL,
    
    PRIMARY KEY (user_id, bakery_item_id),
    
    FOREIGN KEY (user_id) REFERENCES users(user_id)
        ON DELETE CASCADE,
    
    FOREIGN KEY (bakery_item_id) REFERENCES bakery_items(bakery_item_id)
        ON DELETE CASCADE
);