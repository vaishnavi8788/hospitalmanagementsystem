-- Hospital DB schema (minimal for demo)
CREATE TABLE IF NOT EXISTS patient (
  id INT AUTO_INCREMENT PRIMARY KEY,
  patient_id VARCHAR(50) UNIQUE,
  name VARCHAR(150),
  email VARCHAR(150) UNIQUE,
  contact VARCHAR(10) UNIQUE,
  password_hash VARCHAR(255),
  salt VARCHAR(128),
  registration_date DATETIME,
  status VARCHAR(20),
  failed_login_count INT DEFAULT 0,
  last_login DATETIME
);

CREATE TABLE IF NOT EXISTS doctor (
  id INT AUTO_INCREMENT PRIMARY KEY,
  doctor_id VARCHAR(50) UNIQUE,
  name VARCHAR(150),
  email VARCHAR(150) UNIQUE,
  specialization VARCHAR(100),
  consultation_fee DECIMAL(10,2),
  experience_years INT,
  status VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS appointment (
  id INT AUTO_INCREMENT PRIMARY KEY,
  appointment_id VARCHAR(60) UNIQUE,
  patient_id INT,
  doctor_id INT,
  slot_datetime DATETIME,
  status VARCHAR(30),
  fees_paid BOOLEAN DEFAULT FALSE,
  fee_amount DECIMAL(10,2),
  created_on DATETIME,
  FOREIGN KEY (patient_id) REFERENCES patient(id),
  FOREIGN KEY (doctor_id) REFERENCES doctor(id)
);

CREATE TABLE IF NOT EXISTS payment (
  id INT AUTO_INCREMENT PRIMARY KEY,
  payment_id VARCHAR(60) UNIQUE,
  appointment_id INT,
  amount DECIMAL(10,2),
  payment_date DATETIME,
  FOREIGN KEY (appointment_id) REFERENCES appointment(id)
);

-- sample doctor
INSERT INTO doctor (doctor_id, name, email, specialization, consultation_fee, experience_years, status)
VALUES ('DOC-1001','Dr. A','dr.a@example.com','General',800.00,5,'Available')
ON DUPLICATE KEY UPDATE name=name;

