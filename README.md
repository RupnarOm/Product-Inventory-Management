# Product Inventory Management System

A REST API developed using Spring Boot and MySQL to manage product inventory.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Lombok
- Postman

## Features

- Add new products
- View all products
- Search product by ID
- Update product details
- Delete products
- Filter products by category
- Input validation

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/products | Create Product |
| GET | /api/products | Get All Products |
| GET | /api/products/{id} | Get Product By ID |
| PUT | /api/products/{id} | Update Product |
| DELETE | /api/products/{id} | Delete Product |
| GET | /api/products/category/{category} | Filter Products |

## Validation Rules

- Product name is mandatory.
- Category is mandatory.
- Price must be greater than zero.
- Quantity cannot be negative.

## HTTP Status Codes

- 200 - Success
- 201 - Created
- 204 - Deleted
- 400 - Bad Request
- 404 - Product Not Found

## Author

RupnarOm