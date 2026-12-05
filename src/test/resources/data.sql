INSERT INTO agence (id_agence, nom, ville, adresse, telephone) VALUES
    (1, 'Agence Tunis', 'Tunis', 'Centre ville', '71000001'),
    (2, 'Agence Sousse', 'Sousse', 'Boulevard Farhat Hached', '73000002'),
    (3, 'Auto Tunis', 'Ariana', 'La Soukra', '71000003');

INSERT INTO vehicule (id_vehicule, immatriculation, marque, modele, categorie, tarif_journalier, statut, agence_id_agence) VALUES
    (1, 'TN-1001', 'Peugeot', '208', 'CITADINE', 45.00, 'DISPONIBLE', 1),
    (2, 'TN-1002', 'Peugeot', '3008', 'SUV', 110.00, 'DISPONIBLE', 2),
    (3, 'TN-1003', 'Toyota', 'Corolla', 'BERLINE', 95.00, 'LOUE', 1),
    (4, 'TN-1004', 'BMW', 'X5', 'SUV', 150.00, 'MAINTENANCE', 2),
    (5, 'TN-1005', 'Renault', 'Clio', 'CITADINE', 80.00, 'DISPONIBLE', 3),
    (6, 'TN-1006', 'Mercedes', 'Classe C', 'BERLINE', 120.00, 'DISPONIBLE', 1),
    (7, 'TN-1007', 'Dacia', 'Duster', 'SUV', 49.00, 'LOUE', 3),
    (8, 'TN-1008', 'Peugeot', '508', 'BERLINE', 75.00, 'DISPONIBLE', 2);

INSERT INTO client (id_client, nom, prenom, email, telephone, num_permis, date_inscription) VALUES
    (1, 'Ben Ali', 'Sami', 'sami@example.test', '20000001', 'PERMIS-001', '2025-01-01'),
    (2, 'Trabelsi', 'Amira', 'amira@example.test', '20000002', 'PERMIS-002', '2025-02-01');

INSERT INTO reservation (id_reservation, date_debut, date_fin, statut, vehicule_id_vehicule, client_id_client) VALUES
    (1, '2026-01-10', '2026-01-15', 'CONFIRMEE', 1, 1),
    (2, '2026-02-10', '2026-02-20', 'EN_ATTENTE', 2, 1),
    (3, '2025-12-10', '2026-03-15', 'TERMINEE', 3, 1),
    (4, '2026-04-10', '2026-04-15', 'CONFIRMEE', 5, 2),
    (5, '2026-05-10', '2026-05-15', 'EN_ATTENTE', 8, 2);

INSERT INTO maintenance (id_maintenance, date_debut, date_fin, description, vehicule_id_vehicule) VALUES
    (1, '2026-01-15', '2026-01-20', 'Revision periodique', 4),
    (2, '2026-03-01', '2026-03-05', 'Remplacement des pneus', 7);