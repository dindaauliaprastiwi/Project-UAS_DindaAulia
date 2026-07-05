use klinik_gigi;
CREATE TABLE pengguna (
    id_pengguna INT AUTO_INCREMENT PRIMARY KEY,
    nama_pengguna VARCHAR(50),
    kata_sandi VARCHAR(50)
);

INSERT INTO pengguna (nama_pengguna, kata_sandi)
VALUES ('admin', '123');

CREATE TABLE pasien (
    id_pasien INT AUTO_INCREMENT PRIMARY KEY,
    nama_pasien VARCHAR(100),
    alamat TEXT,
    no_hp VARCHAR(15)
);

CREATE TABLE reservasi (
    id_reservasi INT AUTO_INCREMENT PRIMARY KEY,
    id_pasien INT,
    tanggal DATE,
    keluhan VARCHAR(100),
    FOREIGN KEY (id_pasien) REFERENCES pasien(id_pasien)
);

ALTER TABLE reservasi
ADD COLUMN status_reservasi ENUM(
    'Menunggu',
    'Dikonfirmasi',
    'Selesai',
    'Dibatalkan'
) DEFAULT 'Menunggu';