create database catalogmanagementDB;

use catalogmanagementDB;

create table Catalog(
catalog_id int primary key,
catalog_name varchar(255),
start_date date,
end_date date,
is_active boolean default true);

create table Category(
category_id int primary key,
category_name varchar(255),
category_description varchar(255));

CREATE TABLE CatalogRootCategoryMapping(
catalog_id INT,
category_id INT,
priority INT NOT NULL,
PRIMARY KEY (catalog_id,category_id),
FOREIGN KEY(catalog_id) REFERENCES catalog(catalog_id) ON DELETE CASCADE,
FOREIGN KEY(category_id) REFERENCES category (category_id) ON DELETE CASCADE
);

CREATE TABLE ParentChildCategoryMapping(
parent_category_id INT,
child_category_id INT,
priority INT NOT NULL,
catalog_id INT,
PRIMARY KEY (parent_category_id,child_category_id,catalog_id),
FOREIGN KEY(parent_category_id) REFERENCES Category(category_id) ON DELETE CASCADE,
FOREIGN KEY(child_category_id) REFERENCES Category (category_id) ON DELETE CASCADE,
FOREIGN KEY(catalog_id) REFERENCES Catalog(catalog_id) ON DELETE CASCADE );

CREATE TABLE Product(
product_id INT PRIMARY KEY,
product_name VARCHAR(255),
product_description VARCHAR(255));

CREATE TABLE CategoryProductMapping(
product_id INT,
category_id INT,
catalog_id INT,
PRIMARY KEY (product_id,category_id,catalog_id),
FOREIGN KEY (product_id) REFERENCES Product (product_id) ON DELETE CASCADE,
FOREIGN KEY (category_id) REFERENCES Category (category_id) ON DELETE CASCADE,
FOREIGN KEY(catalog_id) REFERENCES Catalog (catalog_id) ON DELETE CASCADE
);

CREATE TABLE Sku(
sku_id INT PRIMARY KEY,
product_id INT,
price DECIMAL (10,2),
quantity INT,
FOREIGN KEY (product_id) REFERENCES Product(product_id));

CREATE TABLE SkuAttributeMapping(
sku_id INT,
attribute_name varchar(255),
value VARCHAR(255),
PRIMARY KEY (sku_id, attribute_name),
FOREIGN KEY(sku_id) REFERENCES Sku(sku_id) ON DELETE CASCADE);

INSERT INTO Catalog(catalog_id, catalog_name, start_date, end_date, is_active) 
VALUES
(1, 'Catalog 1', '2025-01-01', '2025-12-31', true),
(2, 'Catalog 2', '2025-02-15', '2025-06-30', true),
(3, 'Catalog 3', '2025-03-01', '2025-09-30', true),
(4, 'Catalog 4', '2025-10-01', '2025-12-31', false),
(5, 'Catalog 5', '2025-01-10', '2025-11-30', true);

INSERT INTO Category(category_id, category_name, category_description) 
VALUES
(1, 'Category 1', 'Description 1'),
(2, 'Category 2', 'Description 2'),
(3, 'Category 3', 'Description 3'),
(4, 'Category 4', 'Description 4'),
(5, 'Category 5', 'Description 5'),
(6, 'Category 6', 'Description 6'),
(7, 'Category 7', 'Description 7'),
(8, 'Category 8', 'Description 8'),
(9, 'Category 9', 'Description 9'),
(10, 'Category 10', 'Description 10'),
(11, 'Category 11', 'Description 11');

INSERT INTO CatalogRootCategoryMapping(catalog_id, category_id, priority)
VALUES
(1, 1, 1),
(1, 2, 3),
(1, 4, 2),
(2, 3, 1),
(2, 1, 2),
(2, 5, 3);

INSERT INTO ParentChildCategoryMapping(parent_category_id, child_category_id, priority, catalog_id)
VALUES
(1, 3, 1, 1),
(4, 5, 1, 1),
(4, 9, 2, 1),
(4, 10, 3, 1),
(2, 6, 1, 1),
(3, 7, 1, 1),
(3, 8, 2, 1),
(5, 11, 1, 1);

INSERT INTO Product(product_id, product_name, product_description) 
VALUES
(1, 'Product 1', 'Description 1'),
(2, 'Product 2', 'Description 2'),
(3, 'Product 3', 'Description 3'),
(4, 'Product 4', 'Description 4'),
(5, 'Product 5', 'Description 5'),
(6, 'Product 6', 'Description 6'),
(7, 'Product 7', 'Description 7'),
(8, 'Product 8', 'Description 8'),
(9, 'Product 9', 'Description 9'),
(10, 'Product 10', 'Description 10'),
(11, 'Product 11', 'Description 11');

INSERT INTO CategoryProductMapping(product_id, category_id, catalog_id)
VALUES
(1, 1, 1),
(3, 1, 1),
(5, 1, 1),
(6, 1, 1),
(2, 2, 1),
(4, 2, 1),
(3, 3, 1),
(6, 3, 1),
(7, 3, 1),
(8, 3, 1),
(9, 3, 1),
(1, 4, 1),
(10, 4, 1),
(1, 5, 1),
(10, 5, 1),
(11, 5, 1),
(6, 5, 1),
(5, 5, 1);

INSERT INTO Sku(sku_id, product_id, price, quantity) 
VALUES
(1, 1, 1000.00, 5),
(2, 1, 2000.00, 2),
(3, 1, 3000.00, 0),
(4, 2, 4000.00, 1),
(5, 2, 5000.00, 11),
(6, 3, 6000.00, 29),
(7, 3, 7000.00, 18),
(8, 3, 8000.00, 7),
(9, 3, 9000.00, 9),
(10, 4, 10000.00, 1),
(11, 4, 11000.00, 0);

drop table SkuAttributeMapping;

INSERT INTO SkuAttributeMapping(sku_id, attribute_name, value)
VALUES
(1, 'attribute 1', '1000'),
(1, 'attribute 2', '2000'),
(1, 'attribute 3', 'value 1'),
(1, 'attribute 5', '200'),
(2, 'attribute 1', '3000'),
(2, 'attribute 4', '5000'),
(2, 'attribute 5', '6000'),
(3, 'attribute 2', 'value 1'),
(3, 'attribute 3', 'value 2'),
(4, 'attribute 5', '2000'),
(5, 'attribute 6', '100'),
(5, 'attribute 7', '5000'),
(6, 'attribute 3', 'value 1'),
(7, 'attribute 1', '7000'),
(8, 'attribute 5', 'value 2'),
(9, 'attribute 5', '5000');