

CREATE TABLE chocolates (
id INT AUTO_INCREMENT,
chocolate_name VARCHAR(20) UNIQUE NOT NULL,
color VARCHAR(100) NOT NULL,
filling VARCHAR(100),
veg BOOLEAN NOT NULL,
image VARCHAR(1000) NOT NULL,
price DOUBLE NOT NULL,
PRIMARY KEY(id)
);
CREATE TABLE cakes(
id INT AUTO_INCREMENT,
name VARCHAR(50) UNIQUE NOT NULL ,
image VARCHAR(1000) NOT NULL,
price DOUBLE NOT NULL,
veg BOOLEAN NOT NULL,
description VARCHAR(255) NOT NULL,
PRIMARY KEY(id)
);
CREATE TABLE cookies(
id INT AUTO_INCREMENT,
name VARCHAR(50) UNIQUE NOT NULL ,
image VARCHAR(1000) NOT NULL,
veg BOOLEAN NOT NULL,
amount INT NOT NULL,
description VARCHAR(255) NOT NULL,
PRIMARY KEY(id)
);

INSERT INTO cakes (name, image, price, description, veg) VALUES
('עוגת שוקולד קלאסית', 'https://example.com/images/chocolate_cake.jpg', 49.90, 'עוגת שוקולד עשירה עם ציפוי גנאש מריר', TRUE),
('עוגת גבינה אפויה', 'https://example.com/images/cheesecake.jpg', 55.00, 'עוגת גבינה אפויה בתנור עם תחתית ביסקוויטים', TRUE),
('עוגת גזר עם אגוזים', 'https://example.com/images/carrot_cake.jpg', 42.50, 'עוגת גזר עסיסית עם אגוזי מלך וציפוי גבינת שמנת', TRUE),
('עוגת וניל עם תותים', 'https://example.com/images/vanilla_strawberry_cake.jpg', 59.00, 'עוגת וניל רכה עם שכבות תותים וקצפת', TRUE);



INSERT INTO chocolates (chocolate_name, color, filling, veg, image,price) VALUES
('Dark Bliss', 'Dark Brown', 'Hazelnut Cream', true, 'https://www.pexels.com/photo/assorted-dark-chocolates-1234567/',10),
('Milk Magic', 'Milk Chocolate', 'Caramel', false, 'https://www.pexels.com/photo/milk-chocolate-bar-2345678/',10),
('White Dream', 'White', 'Vanilla', true, 'https://www.pexels.com/photo/white-chocolate-pieces-3456789/',12),
('Ruby Kiss', 'Pink', 'Raspberry', false, 'https://www.pexels.com/photo/ruby-chocolate-truffles-4567890/',12),
('Minty Night', 'Dark Brown with Green', 'Mint Cream', true, 'https://www.pexels.com/photo/mint-chocolate-bar-5678901/',10);
