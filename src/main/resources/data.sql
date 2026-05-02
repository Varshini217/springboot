-- Populate Authors
INSERT INTO authors (name, nationality, birth_year, email) VALUES ('J.K. Rowling', 'British', 1965, 'jk@example.com');
INSERT INTO authors (name, nationality, birth_year, email) VALUES ('George R.R. Martin', 'American', 1948, 'grrm@example.com');
INSERT INTO authors (name, nationality, birth_year, email) VALUES ('J.R.R. Tolkien', 'British', 1892, 'jrrt@example.com');
INSERT INTO authors (name, nationality, birth_year, email) VALUES ('Agatha Christie', 'British', 1890, 'agatha@example.com');
INSERT INTO authors (name, nationality, birth_year, email) VALUES ('Stephen King', 'American', 1947, 'stephen@example.com');
INSERT INTO authors (name, nationality, birth_year, email) VALUES ('Isaac Asimov', 'American', 1920, 'isaac@example.com');
INSERT INTO authors (name, nationality, birth_year, email) VALUES ('Arthur C. Clarke', 'British', 1917, 'arthur@example.com');
INSERT INTO authors (name, nationality, birth_year, email) VALUES ('Harper Lee', 'American', 1926, 'harper@example.com');
INSERT INTO authors (name, nationality, birth_year, email) VALUES ('F. Scott Fitzgerald', 'American', 1896, 'fscott@example.com');
INSERT INTO authors (name, nationality, birth_year, email) VALUES ('Jane Austen', 'British', 1775, 'jane@example.com');

-- Populate Books
INSERT INTO books (title, genre, published_year, price, author_id) VALUES ('Harry Potter and the Sorcerer''s Stone', 'Fantasy', 1997, 19.99, 1);
INSERT INTO books (title, genre, published_year, price, author_id) VALUES ('A Game of Thrones', 'Fantasy', 1996, 25.50, 2);
INSERT INTO books (title, genre, published_year, price, author_id) VALUES ('The Fellowship of the Ring', 'Fantasy', 1954, 22.00, 3);
INSERT INTO books (title, genre, published_year, price, author_id) VALUES ('And Then There Were None', 'Mystery', 1939, 14.99, 4);
INSERT INTO books (title, genre, published_year, price, author_id) VALUES ('The Shining', 'Horror', 1977, 18.50, 5);
INSERT INTO books (title, genre, published_year, price, author_id) VALUES ('Foundation', 'Sci-Fi', 1951, 15.99, 6);
INSERT INTO books (title, genre, published_year, price, author_id) VALUES ('2001: A Space Odyssey', 'Sci-Fi', 1968, 16.50, 7);
INSERT INTO books (title, genre, published_year, price, author_id) VALUES ('To Kill a Mockingbird', 'Fiction', 1960, 12.99, 8);
INSERT INTO books (title, genre, published_year, price, author_id) VALUES ('The Great Gatsby', 'Fiction', 1925, 10.99, 9);
INSERT INTO books (title, genre, published_year, price, author_id) VALUES ('Pride and Prejudice', 'Romance', 1813, 9.99, 10);
