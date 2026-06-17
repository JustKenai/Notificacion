CREATE TABLE IF NOT EXISTS notificacion (
  id bigint(20) NOT NULL AUTO_INCREMENT PRIMARY KEY,
  mensaje varchar(255) NOT NULL
);

INSERT INTO notificacion (id, mensaje) VALUES
(1, '🔔 Plan a punto de vencer. Realizar pago PRONTO'),
(2, '🔔 Descuento especial por navidad. 80% de descuento');