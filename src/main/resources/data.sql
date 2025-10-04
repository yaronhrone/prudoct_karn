

CREATE TABLE items (
id INT AUTO_INCREMENT,
name VARCHAR(20) UNIQUE NOT NULL,
description VARCHAR(1255) NOT NULL,
veg BOOLEAN NOT NULL,
image VARCHAR(1000) NOT NULL,
price DOUBLE NOT NULL,
category VARCHAR(20) NOT NULL,
PRIMARY KEY(id)
);


INSERT INTO items (name, image, price, description, veg) VALUES
('עוגת שוקולד קלאסית', 'https://example.com/images/chocolate_cake.jpg', 49.90, 'עוגת שוקולד עשירה עם ציפוי גנאש מריר', TRUE),
('עוגת גבינה אפויה', 'https://example.com/images/cheesecake.jpg', 55.00, 'עוגת גבינה אפויה בתנור עם תחתית ביסקוויטים', TRUE),
('עוגת גזר עם אגוזים', 'https://example.com/images/carrot_cake.jpg', 42.50, 'עוגת גזר עסיסית עם אגוזי מלך וציפוי גבינת שמנת', TRUE),
('עוגת וניל עם תותים', 'https://example.com/images/vanilla_strawberry_cake.jpg', 59.00, 'עוגת וניל רכה עם שכבות תותים וקצפת', TRUE);



INSERT INTO items (name, description, veg, image,price) VALUES
('Dark Bliss', 'Dark Brown Hazelnut Cream', true, 'https://images.pexels.com/photos/1234567/pexels-photo-1234567.jpeg',10),
('Milk Magic', 'Milk Chocolate Caramel', false, 'https://media.istockphoto.com/id/1276645382/photo/chocolate-assortment-background-top-view-of-different-kinds-of-chocolate.jpg?b=1&s=612x612&w=0&k=20&c=ZQ8Hgeb3akXbi3d6faOrGi902WgGs50LyCX6ueG0_I0=',10),
('White Dream', 'White Vanilla', true, 'https://www.pexels.com/photo/white-chocolate-pieces-3456789/',12),
('Ruby Kiss', 'Pink Raspberry', false, 'https://www.pexels.com/photo/ruby-chocolate-truffles-4567890/',12),
('Minty Night', 'Dark Brown with Green Mint Cream', true, 'https://www.pexels.com/photo/mint-chocolate-bar-5678901/',10);


INSERT INTO items (name, description, veg, image, price) VALUES
('Dark Almond', 'Dark Brown Almond', true, 'dark_almond.jpg', 12.0),
('Milk Hazelnut', 'Light Brown Hazelnut Cream', true, 'milk_hazelnut.jpg', 10.0),
('White Strawberry', 'White Strawberry Cream', true, 'white_strawberry.jpg', 11.5),
('Caramel Delight', 'Golden Brown Caramel', true, 'caramel_delight.jpg', 9.5),
('Mint Crunch', 'Dark Green Tint Mint Cream', true, 'mint_crunch.jpg', 10.5),
('Coffee Truffle', 'Dark Brown Coffee Ganache', true, 'coffee_truffle.jpg', 13.0),
('Pistachio Dream', 'Light Green Tint Pistachio Cream', true, 'pistachio_dream.jpg', 14.0),
('Coconut Bliss', 'White Brown Tint Coconut Flakes', true, 'coconut_bliss.jpg', 12.5),
('Raspberry Dark', 'Dark Red Tint Raspberry Jam', true, 'raspberry_dark.jpg', 13.5),
('Orange Zest', 'Dark Brown with Orange Tint Orange Cream', true, 'orange_zest.jpg', 11.0),
('Peanut Butter Cup', 'Milk Brown Peanut Butter', true, 'peanut_butter_cup.jpg', 9.0),
('Honey Nougat', 'Golden Brown Honey Nougat', true, 'honey_nougat.jpg', 12.0);
