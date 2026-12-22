BEGIN;

INSERT INTO owner (id, first_name, last_name, tax_code)
VALUES
    (1, 'Jason', 'Duval', 'JASDUV'),
    (2, 'Lucia', 'Caminos', 'LUCCAM')
    ON CONFLICT (id) DO NOTHING;

INSERT INTO vehicle (id, brand, model, license_plate, owner_id)
VALUES
    (1, 'Vapid', 'Ganado', 'AB123CD', 1),
    (2, 'Truffade', 'Thrax', 'EF456GH', 2),
    (12, 'grotti', 'status rsx', 'AL294LA', 1)
    ON CONFLICT (id) DO NOTHING;

INSERT INTO service (id, status, vehicle_id, arrived_at, started_at, finished_at, delivered_at)
VALUES
    (1, 'RITIRATO', 1, '2026-11-04 16:44:49', '2026-11-05 17:45:05', '2026-11-06 16:46:09', '2026-11-07 16:46:17'),
    (2, 'RITIRATO', 1, '2026-11-25 16:47:12', '2026-11-25 17:47:20', '2026-11-27 17:53:46', '2026-11-28 17:54:03'),
    (4, 'IN LAVORAZIONE', 2, '2026-11-04 16:59:07', '2026-11-08 17:00:14', NULL, NULL),
    (10, 'RITIRATO', 12, '2026-12-19 18:14:22.783238', '2026-12-20 00:14:31.146799', '2026-12-20 00:15:33.288212', '2026-12-20 00:15:35.370507'),
    (11, 'ARRIVATO', 1, '2026-12-19 18:17:20.361987', NULL, NULL, NULL)
    ON CONFLICT (id) DO NOTHING;

-- Riallinea le sequenze degli ID agli ultimi valori inseriti
SELECT setval(pg_get_serial_sequence('owner', 'id'), COALESCE((SELECT MAX(id) FROM owner), 1), true);
SELECT setval(pg_get_serial_sequence('vehicle', 'id'), COALESCE((SELECT MAX(id) FROM vehicle), 1), true);
SELECT setval(pg_get_serial_sequence('service', 'id'), COALESCE((SELECT MAX(id) FROM service), 1), true);

COMMIT;