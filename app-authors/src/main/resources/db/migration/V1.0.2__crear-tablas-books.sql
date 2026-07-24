CREATE TABLE books
(
    isbn  VARCHAR(255) NOT NULL,
    price DECIMAL,
    title VARCHAR(255),
    CONSTRAINT pk_books PRIMARY KEY (isbn)
);

INSERT INTO books (isbn, price, title)
VALUES ('9780060851154',10.60,'Good Omens');

INSERT INTO books (isbn, price, title)
VALUES ('9780060859087',15.00,'Talisman');

INSERT INTO books (isbn, price, title)
VALUES ('9780060851234',40.60,'Good Bad');

CREATE TABLE inventory
(
    book_isbn VARCHAR(255) NOT NULL,
    sold      INTEGER,
    supplied  INTEGER,
    CONSTRAINT pk_inventory PRIMARY KEY (book_isbn)
);

ALTER TABLE inventory
    ADD CONSTRAINT FK_INVENTORY_ON_BOOK_ISBN FOREIGN KEY (book_isbn) REFERENCES books (isbn);

INSERT INTO  inventory (book_isbn, sold, supplied)
VALUES (9780060851154, 10,10);

INSERT INTO  inventory (book_isbn, sold, supplied)
VALUES (9780060859087, 10,10);

INSERT INTO  inventory (book_isbn, sold, supplied)
VALUES (9780060851234, 10,10);

INSERT INTO books_authors (books_isbn, authors_id)
VALUES ('9780060851154',1);

INSERT INTO books_authors (books_isbn, authors_id)
VALUES ('9780060859087',2);

INSERT INTO books_authors (books_isbn, authors_id)
VALUES ('9780060851234',3);

INSERT INTO books_authors (books_isbn, authors_id)
VALUES ('9780060851234',1);