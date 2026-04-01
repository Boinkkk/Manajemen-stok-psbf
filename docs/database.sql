-- ============================================================
-- PDM - Sistem Informasi Manajemen Stok dan Distribusi
--       Jamu Madura
-- Database : MySQL
-- ============================================================

CREATE DATABASE IF NOT EXISTS db_jamu_madura
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE db_jamu_madura;

-- ============================================================
-- 1. TABEL ROLE
-- ============================================================
CREATE TABLE role (
    id_role       INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    nama_role     VARCHAR(50)     NOT NULL,
    deskripsi     VARCHAR(255)        NULL,
    created_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP
                                         ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT pk_role PRIMARY KEY (id_role),
    CONSTRAINT uq_role_nama UNIQUE (nama_role)
) ENGINE=InnoDB;

-- ============================================================
-- 2. TABEL PENGGUNA
-- ============================================================
CREATE TABLE pengguna (
    id_pengguna   INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    id_role       INT UNSIGNED    NOT NULL,
    nama_lengkap  VARCHAR(100)    NOT NULL,
    username      VARCHAR(50)     NOT NULL,
    password      VARCHAR(255)    NOT NULL,
    email         VARCHAR(100)    NOT NULL,
    status        ENUM('aktif','nonaktif')
                                  NOT NULL DEFAULT 'aktif',
    created_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP
                                         ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT pk_pengguna   PRIMARY KEY (id_pengguna),
    CONSTRAINT uq_username   UNIQUE (username),
    CONSTRAINT uq_email      UNIQUE (email),
    CONSTRAINT fk_pengguna_role
        FOREIGN KEY (id_role)
        REFERENCES role (id_role)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ============================================================
-- 3. TABEL AUDIT TRAIL
-- ============================================================
CREATE TABLE audit_trail (
    id_audit      INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    id_pengguna   INT UNSIGNED    NOT NULL,
    aksi          VARCHAR(50)     NOT NULL,
    modul         VARCHAR(50)     NOT NULL,
    data_lama     JSON                NULL,
    data_baru     JSON                NULL,
    ip_address    VARCHAR(45)         NULL,
    waktu_aksi    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_audit_trail PRIMARY KEY (id_audit),
    CONSTRAINT fk_audit_pengguna
        FOREIGN KEY (id_pengguna)
        REFERENCES pengguna (id_pengguna)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ============================================================
-- 4. TABEL KATEGORI
-- ============================================================
CREATE TABLE kategori (
    id_kategori   INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    nama_kategori VARCHAR(100)    NOT NULL,
    deskripsi     VARCHAR(255)        NULL,
    created_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP
                                         ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT pk_kategori        PRIMARY KEY (id_kategori),
    CONSTRAINT uq_kategori_nama   UNIQUE (nama_kategori)
) ENGINE=InnoDB;

-- ============================================================
-- 5. TABEL SATUAN
-- ============================================================
CREATE TABLE satuan (
    id_satuan     INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    nama_satuan   VARCHAR(50)     NOT NULL,
    singkatan     VARCHAR(10)     NOT NULL,
    created_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP
                                         ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT pk_satuan        PRIMARY KEY (id_satuan),
    CONSTRAINT uq_satuan_nama   UNIQUE (nama_satuan)
) ENGINE=InnoDB;

-- ============================================================
-- 6. TABEL PRODUK
-- ============================================================
CREATE TABLE produk (
    id_produk     INT UNSIGNED        NOT NULL AUTO_INCREMENT,
    id_kategori   INT UNSIGNED        NOT NULL,
    id_satuan     INT UNSIGNED        NOT NULL,
    kode_produk   VARCHAR(30)         NOT NULL,
    nama_produk   VARCHAR(150)        NOT NULL,
    harga_satuan  DECIMAL(15,2)       NOT NULL DEFAULT 0,
    stok_terkini  INT                 NOT NULL DEFAULT 0,
    stok_minimum  INT                 NOT NULL DEFAULT 0,
    deskripsi     TEXT                    NULL,
    created_at    DATETIME            NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at    DATETIME            NOT NULL DEFAULT CURRENT_TIMESTAMP
                                             ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT pk_produk        PRIMARY KEY (id_produk),
    CONSTRAINT uq_kode_produk   UNIQUE (kode_produk),
    CONSTRAINT uq_nama_produk   UNIQUE (nama_produk),
    CONSTRAINT fk_produk_kategori
        FOREIGN KEY (id_kategori)
        REFERENCES kategori (id_kategori)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_produk_satuan
        FOREIGN KEY (id_satuan)
        REFERENCES satuan (id_satuan)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT chk_stok_terkini  CHECK (stok_terkini  >= 0),
    CONSTRAINT chk_stok_minimum  CHECK (stok_minimum  >= 0),
    CONSTRAINT chk_harga_satuan  CHECK (harga_satuan  >= 0)
) ENGINE=InnoDB;

-- ============================================================
-- 7. TABEL BATCH
-- ============================================================
CREATE TABLE batch (
    id_batch          INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    id_produk         INT UNSIGNED    NOT NULL,
    nomor_batch       VARCHAR(50)     NOT NULL,
    tanggal_produksi  DATE                NULL,
    tanggal_expired   DATE            NOT NULL,
    keterangan        VARCHAR(255)        NULL,
    created_at        DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_batch PRIMARY KEY (id_batch),
    CONSTRAINT uq_batch_produk  UNIQUE (id_produk, nomor_batch),
    CONSTRAINT fk_batch_produk
        FOREIGN KEY (id_produk)
        REFERENCES produk (id_produk)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ============================================================
-- 8. TABEL SUPPLIER
-- ============================================================
CREATE TABLE supplier (
    id_supplier     INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    kode_supplier   VARCHAR(20)     NOT NULL,
    nama_supplier   VARCHAR(150)    NOT NULL,
    alamat          TEXT                NULL,
    telepon         VARCHAR(20)         NULL,
    email           VARCHAR(100)        NULL,
    kontak_person   VARCHAR(100)        NULL,
    created_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP
                                           ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT pk_supplier        PRIMARY KEY (id_supplier),
    CONSTRAINT uq_kode_supplier   UNIQUE (kode_supplier)
) ENGINE=InnoDB;

-- ============================================================
-- 9. TABEL DISTRIBUTOR
-- ============================================================
CREATE TABLE distributor (
    id_distributor    INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    kode_distributor  VARCHAR(20)     NOT NULL,
    nama_distributor  VARCHAR(150)    NOT NULL,
    alamat            TEXT                NULL,
    telepon           VARCHAR(20)         NULL,
    email             VARCHAR(100)        NULL,
    kontak_person     VARCHAR(100)        NULL,
    created_at        DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at        DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP
                                             ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT pk_distributor        PRIMARY KEY (id_distributor),
    CONSTRAINT uq_kode_distributor   UNIQUE (kode_distributor)
) ENGINE=InnoDB;

-- ============================================================
-- 10. TABEL STOK MASUK (Header)
-- ============================================================
CREATE TABLE stok_masuk (
    id_stok_masuk     INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    id_supplier       INT UNSIGNED    NOT NULL,
    id_pengguna       INT UNSIGNED    NOT NULL,
    nomor_transaksi   VARCHAR(30)     NOT NULL,
    tanggal_masuk     DATE            NOT NULL,
    catatan           TEXT                NULL,
    created_at        DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_stok_masuk            PRIMARY KEY (id_stok_masuk),
    CONSTRAINT uq_stok_masuk_nomor      UNIQUE (nomor_transaksi),
    CONSTRAINT fk_stok_masuk_supplier
        FOREIGN KEY (id_supplier)
        REFERENCES supplier (id_supplier)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_stok_masuk_pengguna
        FOREIGN KEY (id_pengguna)
        REFERENCES pengguna (id_pengguna)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ============================================================
-- 11. TABEL DETAIL STOK MASUK
-- ============================================================
CREATE TABLE detail_stok_masuk (
    id_detail_masuk   INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    id_stok_masuk     INT UNSIGNED    NOT NULL,
    id_produk         INT UNSIGNED    NOT NULL,
    id_batch          INT UNSIGNED    NOT NULL,
    jumlah            INT             NOT NULL,
    harga_beli        DECIMAL(15,2)   NOT NULL DEFAULT 0,
    subtotal          DECIMAL(15,2)   NOT NULL DEFAULT 0,
    CONSTRAINT pk_detail_stok_masuk PRIMARY KEY (id_detail_masuk),
    CONSTRAINT fk_detail_masuk_header
        FOREIGN KEY (id_stok_masuk)
        REFERENCES stok_masuk (id_stok_masuk)
        ON UPDATE CASCADE
        ON DELETE CASCADE,
    CONSTRAINT fk_detail_masuk_produk
        FOREIGN KEY (id_produk)
        REFERENCES produk (id_produk)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_detail_masuk_batch
        FOREIGN KEY (id_batch)
        REFERENCES batch (id_batch)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT chk_detail_masuk_jumlah CHECK (jumlah > 0),
    CONSTRAINT chk_detail_masuk_harga  CHECK (harga_beli >= 0)
) ENGINE=InnoDB;

-- ============================================================
-- 12. TABEL ORDER DISTRIBUSI (Header)
-- ============================================================
CREATE TABLE order_distribusi (
    id_order          INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    id_distributor    INT UNSIGNED    NOT NULL,
    id_pengguna       INT UNSIGNED    NOT NULL,
    nomor_order       VARCHAR(30)     NOT NULL,
    tanggal_order     DATE            NOT NULL,
    tanggal_diproses  DATE                NULL,
    status            ENUM('pending','disetujui','ditolak','selesai')
                                      NOT NULL DEFAULT 'pending',
    catatan           TEXT                NULL,
    created_at        DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at        DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP
                                             ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT pk_order_distribusi      PRIMARY KEY (id_order),
    CONSTRAINT uq_order_nomor           UNIQUE (nomor_order),
    CONSTRAINT fk_order_distributor
        FOREIGN KEY (id_distributor)
        REFERENCES distributor (id_distributor)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_order_pengguna
        FOREIGN KEY (id_pengguna)
        REFERENCES pengguna (id_pengguna)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ============================================================
-- 13. TABEL DETAIL ORDER DISTRIBUSI
-- ============================================================
CREATE TABLE detail_order (
    id_detail_order   INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    id_order          INT UNSIGNED    NOT NULL,
    id_produk         INT UNSIGNED    NOT NULL,
    jumlah_diminta    INT             NOT NULL,
    jumlah_disetujui  INT                 NULL DEFAULT 0,
    harga_satuan      DECIMAL(15,2)   NOT NULL DEFAULT 0,
    subtotal          DECIMAL(15,2)   NOT NULL DEFAULT 0,
    catatan           VARCHAR(255)        NULL,
    CONSTRAINT pk_detail_order PRIMARY KEY (id_detail_order),
    CONSTRAINT fk_detail_order_header
        FOREIGN KEY (id_order)
        REFERENCES order_distribusi (id_order)
        ON UPDATE CASCADE
        ON DELETE CASCADE,
    CONSTRAINT fk_detail_order_produk
        FOREIGN KEY (id_produk)
        REFERENCES produk (id_produk)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT chk_detail_order_diminta    CHECK (jumlah_diminta    > 0),
    CONSTRAINT chk_detail_order_disetujui  CHECK (jumlah_disetujui >= 0)
) ENGINE=InnoDB;

-- ============================================================
-- 14. TABEL STOK KELUAR (Header)
-- ============================================================
CREATE TABLE stok_keluar (
    id_stok_keluar    INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    id_pengguna       INT UNSIGNED    NOT NULL,
    id_distributor    INT UNSIGNED    NOT NULL,
    id_order          INT UNSIGNED        NULL,
    nomor_transaksi   VARCHAR(30)     NOT NULL,
    tanggal_keluar    DATE            NOT NULL,
    catatan           TEXT                NULL,
    created_at        DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_stok_keluar           PRIMARY KEY (id_stok_keluar),
    CONSTRAINT uq_stok_keluar_nomor     UNIQUE (nomor_transaksi),
    CONSTRAINT fk_stok_keluar_pengguna
        FOREIGN KEY (id_pengguna)
        REFERENCES pengguna (id_pengguna)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_stok_keluar_distributor
        FOREIGN KEY (id_distributor)
        REFERENCES distributor (id_distributor)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_stok_keluar_order
        FOREIGN KEY (id_order)
        REFERENCES order_distribusi (id_order)
        ON UPDATE CASCADE
        ON DELETE SET NULL
) ENGINE=InnoDB;

-- ============================================================
-- 15. TABEL DETAIL STOK KELUAR
-- ============================================================
CREATE TABLE detail_stok_keluar (
    id_detail_keluar  INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    id_stok_keluar    INT UNSIGNED    NOT NULL,
    id_produk         INT UNSIGNED    NOT NULL,
    id_batch          INT UNSIGNED    NOT NULL,
    jumlah            INT             NOT NULL,
    harga_jual        DECIMAL(15,2)   NOT NULL DEFAULT 0,
    subtotal          DECIMAL(15,2)   NOT NULL DEFAULT 0,
    CONSTRAINT pk_detail_stok_keluar PRIMARY KEY (id_detail_keluar),
    CONSTRAINT fk_detail_keluar_header
        FOREIGN KEY (id_stok_keluar)
        REFERENCES stok_keluar (id_stok_keluar)
        ON UPDATE CASCADE
        ON DELETE CASCADE,
    CONSTRAINT fk_detail_keluar_produk
        FOREIGN KEY (id_produk)
        REFERENCES produk (id_produk)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_detail_keluar_batch
        FOREIGN KEY (id_batch)
        REFERENCES batch (id_batch)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT chk_detail_keluar_jumlah CHECK (jumlah > 0),
    CONSTRAINT chk_detail_keluar_harga  CHECK (harga_jual >= 0)
) ENGINE=InnoDB;

-- ============================================================
-- 16. TABEL NOTIFIKASI
-- ============================================================
CREATE TABLE notifikasi (
    id_notifikasi   INT UNSIGNED    NOT NULL AUTO_INCREMENT,
    id_produk       INT UNSIGNED    NOT NULL,
    id_pengguna     INT UNSIGNED    NOT NULL,
    jenis           ENUM('stok_minimum','stok_habis','kedaluwarsa')
                                    NOT NULL,
    pesan           VARCHAR(255)    NOT NULL,
    status          ENUM('belum_dibaca','dibaca')
                                    NOT NULL DEFAULT 'belum_dibaca',
    created_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_notifikasi PRIMARY KEY (id_notifikasi),
    CONSTRAINT fk_notifikasi_produk
        FOREIGN KEY (id_produk)
        REFERENCES produk (id_produk)
        ON UPDATE CASCADE
        ON DELETE CASCADE,
    CONSTRAINT fk_notifikasi_pengguna
        FOREIGN KEY (id_pengguna)
        REFERENCES pengguna (id_pengguna)
        ON UPDATE CASCADE
        ON DELETE CASCADE
) ENGINE=InnoDB;

-- ============================================================
-- INDEX TAMBAHAN UNTUK PERFORMA QUERY
-- ============================================================

-- Produk
CREATE INDEX idx_produk_kategori   ON produk         (id_kategori);
CREATE INDEX idx_produk_satuan     ON produk         (id_satuan);
CREATE INDEX idx_produk_stok       ON produk         (stok_terkini);

-- Batch
CREATE INDEX idx_batch_produk      ON batch          (id_produk);
CREATE INDEX idx_batch_expired     ON batch          (tanggal_expired);

-- Stok Masuk
CREATE INDEX idx_stokmasuk_supplier  ON stok_masuk   (id_supplier);
CREATE INDEX idx_stokmasuk_tanggal   ON stok_masuk   (tanggal_masuk);
CREATE INDEX idx_detail_masuk_produk ON detail_stok_masuk (id_produk);

-- Order Distribusi
CREATE INDEX idx_order_distributor ON order_distribusi (id_distributor);
CREATE INDEX idx_order_status      ON order_distribusi (status);
CREATE INDEX idx_order_tanggal     ON order_distribusi (tanggal_order);

-- Stok Keluar
CREATE INDEX idx_stokkeluar_dist   ON stok_keluar    (id_distributor);
CREATE INDEX idx_stokkeluar_order  ON stok_keluar    (id_order);
CREATE INDEX idx_stokkeluar_tgl    ON stok_keluar    (tanggal_keluar);
CREATE INDEX idx_detail_keluar_prd ON detail_stok_keluar (id_produk);

-- Audit Trail
CREATE INDEX idx_audit_pengguna    ON audit_trail    (id_pengguna);
CREATE INDEX idx_audit_modul       ON audit_trail    (modul);
CREATE INDEX idx_audit_waktu       ON audit_trail    (waktu_aksi);

-- Notifikasi
CREATE INDEX idx_notif_produk      ON notifikasi     (id_produk);
CREATE INDEX idx_notif_status      ON notifikasi     (status);

-- ============================================================
-- TRIGGER: Auto Update Stok Setelah Stok Masuk
-- ============================================================
DELIMITER $$

CREATE TRIGGER trg_update_stok_masuk
AFTER INSERT ON detail_stok_masuk
FOR EACH ROW
BEGIN
    UPDATE produk
    SET stok_terkini = stok_terkini + NEW.jumlah
    WHERE id_produk = NEW.id_produk;
END$$

-- ============================================================
-- TRIGGER: Auto Update Stok Setelah Stok Keluar
-- ============================================================
CREATE TRIGGER trg_update_stok_keluar
AFTER INSERT ON detail_stok_keluar
FOR EACH ROW
BEGIN
    DECLARE stok_sekarang INT;

    SELECT stok_terkini INTO stok_sekarang
    FROM produk
    WHERE id_produk = NEW.id_produk;

    IF stok_sekarang < NEW.jumlah THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Stok tidak mencukupi untuk transaksi ini';
    END IF;

    UPDATE produk
    SET stok_terkini = stok_terkini - NEW.jumlah
    WHERE id_produk = NEW.id_produk;
END$$

-- ============================================================
-- TRIGGER: Auto Notifikasi Stok Minimum & Habis
-- ============================================================
CREATE TRIGGER trg_notifikasi_stok
AFTER UPDATE ON produk
FOR EACH ROW
BEGIN
    IF NEW.stok_terkini = 0 AND OLD.stok_terkini > 0 THEN
        INSERT INTO notifikasi (id_produk, id_pengguna, jenis, pesan)
        SELECT NEW.id_produk,
               p.id_pengguna,
               'stok_habis',
               CONCAT('Stok produk "', NEW.nama_produk, '" telah habis')
        FROM pengguna p
        WHERE p.status = 'aktif';

    ELSEIF NEW.stok_terkini <= NEW.stok_minimum
        AND OLD.stok_terkini > NEW.stok_minimum THEN
        INSERT INTO notifikasi (id_produk, id_pengguna, jenis, pesan)
        SELECT NEW.id_produk,
               p.id_pengguna,
               'stok_minimum',
               CONCAT('Stok produk "', NEW.nama_produk,
                      '" mendekati batas minimum (', NEW.stok_terkini, ')')
        FROM pengguna p
        WHERE p.status = 'aktif';
    END IF;
END$$

-- ============================================================
-- TRIGGER: Auto Hitung Subtotal Stok Masuk
-- ============================================================
CREATE TRIGGER trg_subtotal_masuk
BEFORE INSERT ON detail_stok_masuk
FOR EACH ROW
BEGIN
    SET NEW.subtotal = NEW.jumlah * NEW.harga_beli;
END$$

-- ============================================================
-- TRIGGER: Auto Hitung Subtotal Stok Keluar
-- ============================================================
CREATE TRIGGER trg_subtotal_keluar
BEFORE INSERT ON detail_stok_keluar
FOR EACH ROW
BEGIN
    SET NEW.subtotal = NEW.jumlah * NEW.harga_jual;
END$$

-- ============================================================
-- TRIGGER: Auto Hitung Subtotal Order
-- ============================================================
CREATE TRIGGER trg_subtotal_order
BEFORE INSERT ON detail_order
FOR EACH ROW
BEGIN
    SET NEW.subtotal = NEW.jumlah_diminta * NEW.harga_satuan;
END$$

DELIMITER ;

-- ============================================================
-- DATA AWAL (SEED): Role
-- ============================================================
INSERT INTO role (nama_role, deskripsi) VALUES
('Administrator', 'Akses penuh ke seluruh fitur sistem'),
('Staf Gudang',   'Akses operasional harian stok dan distribusi'),
('Manajer',       'Akses monitoring, laporan, dan audit trail');