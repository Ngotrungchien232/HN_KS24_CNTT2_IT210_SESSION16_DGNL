

CREATE DATABASE IF NOT EXISTS session16_dgnl;
USE session16_dgnl;


DROP TABLE IF EXISTS game_item;
DROP TABLE IF EXISTS rarity;

CREATE TABLE rarity (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50) NOT NULL UNIQUE,
  drop_rate DOUBLE NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE game_item (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  item_name VARCHAR(150) NOT NULL,
  game_title VARCHAR(100) NOT NULL,
  market_price DOUBLE NOT NULL,
  drop_date DATE NOT NULL,
  item_image VARCHAR(255),
  rarity_id BIGINT,
  is_tradeable BOOLEAN NOT NULL DEFAULT TRUE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (rarity_id) REFERENCES rarity(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


INSERT INTO rarity (name, drop_rate) VALUES
('Thường', 50.0),
('Hiếm', 30.0),
('Rất Hiếm', 15.0),
('Huyền Thoại', 4.5),
('Siêu Hiếm', 0.5);


INSERT INTO game_item (item_name, game_title, market_price, drop_date, rarity_id, is_tradeable) VALUES
('Kiếm Sáng', 'Dragon Quest', 500000, '2024-01-15', 1, TRUE),
('Áo Giáp Kim Loại', 'Dark Souls', 750000, '2024-02-20', 2, TRUE),
('Pháp Cây Phép Thuật', 'World of Warcraft', 1500000, '2024-03-10', 2, TRUE),
('Nhẫn Quyền Lực', 'The Witcher', 5000000, '2024-04-05', 3, FALSE),
('Chìa Khóa Bí Mật', 'Skyrim', 10000000, '2024-05-01', 4, FALSE);


CREATE INDEX idx_game_item_name ON game_item(item_name);
CREATE INDEX idx_game_item_rarity ON game_item(rarity_id);
CREATE INDEX idx_rarity_name ON rarity(name);


