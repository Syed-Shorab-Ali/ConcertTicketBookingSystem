CREATE TABLE IF NOT EXISTS client (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    version INTEGER DEFAULT 0
);

-- Concert table
CREATE TABLE IF NOT EXISTS concert (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    artist VARCHAR(255) NOT NULL,
    venue VARCHAR(255) NOT NULL,
    date_time TIMESTAMP NOT NULL,
    version INTEGER DEFAULT 0
);

-- Booking table
CREATE TABLE IF NOT EXISTS booking (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    client_id INTEGER NOT NULL,
    concert_id INTEGER NOT NULL,
    total_price INTEGER NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    version INTEGER DEFAULT 0,
    FOREIGN KEY (client_id) REFERENCES client(id),
    FOREIGN KEY (concert_id) REFERENCES concert(id)
);

-- Seat table
CREATE TABLE IF NOT EXISTS seat (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    concert_id INTEGER NOT NULL,
    booking_id INTEGER NULL,
    seat_number VARCHAR(10) NOT NULL,
    seat_type VARCHAR(20) NOT NULL,
    price INTEGER NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE',
    version INTEGER DEFAULT 0,

    FOREIGN KEY (concert_id) REFERENCES concert(id) ON DELETE CASCADE,
    FOREIGN KEY (booking_id) REFERENCES booking(id) ON DELETE SET NULL,

    UNIQUE KEY unique_concert_seat (concert_id, seat_number)
);