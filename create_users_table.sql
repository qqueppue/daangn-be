-- Users 테이블 생성 
CREATE TABLE users (  
    id BIGINT AUTO_INCREMENT PRIMARY KEY,  
    username VARCHAR(50) NOT NULL,  
    email VARCHAR(100) NOT NULL UNIQUE,  
    phone VARCHAR(20),  
    address VARCHAR(200),  
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,  
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP  
); 
  
-- 샘플 데이터 삽입  
INSERT INTO users (username, email, phone, address) VALUES  
('홍길동', 'hong@example.com', '010-1234-5678', '서울시 강남구'),  
('김철수', 'kim@example.com', '010-9876-5432', '부산시 해운대구'),  
('이영희', 'lee@example.com', '010-5555-1234', '대구시 수성구'); 
