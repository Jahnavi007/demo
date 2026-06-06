INSERT IGNORE INTO inventory (name, category, subcategory, manufacturing_date, expiry_date, specification, price, stock, model, seller, location)
VALUES
('Samsung Galaxy S23', 'Electronics', 'Mobile Phones', '2023-01-15', '2028-01-15', '6.1 inch, 8GB RAM, 128GB Storage', 79999.00, 50, 'SM-S911B', 'Samsung India', 'Mumbai'),
('Apple iPhone 15', 'Electronics', 'Mobile Phones', '2023-09-20', '2028-09-20', '6.1 inch, 6GB RAM, 128GB Storage', 79900.00, 30, 'A3090', 'Apple India', 'Delhi'),
('Sony WH-1000XM5', 'Electronics', 'Headphones', '2022-06-10', '2027-06-10', 'Wireless, Noise Cancelling, 30hr battery', 29990.00, 100, 'WH1000XM5', 'Sony India', 'Bangalore'),
('Nike Air Max 270', 'Footwear', 'Sports Shoes', '2023-03-01', '2025-03-01', 'Size 7-11, Lightweight sole', 12995.00, 200, 'AH8050-001', 'Nike', 'Chennai'),
('Whirlpool Refrigerator', 'Appliances', 'Refrigerators', '2023-07-12', '2033-07-12', '265L, 3 Star, Frost Free', 28500.00, 20, 'IF278ELT', 'Whirlpool', 'Hyderabad'),
('Levi 511 Slim Jeans', 'Clothing', 'Jeans', '2023-05-05', '2025-05-05', 'Slim fit, Cotton Stretch, Dark Wash', 3499.00, 300, '04511-1786', 'Levis India', 'Pune'),
('HP Pavilion Laptop', 'Electronics', 'Laptops', '2023-11-01', '2028-11-01', 'Intel i5, 16GB RAM, 512GB SSD, 15.6 inch', 62990.00, 15, '15-EH3004AU', 'HP India', 'Mumbai'),
('Prestige Pressure Cooker', 'Kitchen', 'Cookware', '2023-02-20', '2033-02-20', '5L, Aluminium, ISI Certified', 1450.00, 500, 'PCPKP50', 'Prestige', 'Delhi'),
('Adidas Ultraboost 23', 'Footwear', 'Running Shoes', '2023-04-15', '2025-04-15', 'Size 6-12, Boost midsole, Primeknit', 17999.00, 80, 'GX3033', 'Adidas India', 'Bangalore'),
('LG 43 inch Smart TV', 'Electronics', 'Televisions', '2023-08-22', '2033-08-22', '43 inch, 4K UHD, WebOS, HDR10', 42990.00, 25, '43UQ7500PSF', 'LG India', 'Chennai');
