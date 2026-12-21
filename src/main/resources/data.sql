INSERT INTO sport (id, image, position) VALUES
('running', '/images/sports/running.jpg', 1),
('football', '/images/sports/football.jpg', 2),
('cycling', '/images/sports/cycling.jpg', 3)
ON CONFLICT (id) DO NOTHING;

INSERT INTO sport_translation (sport_id, locale, name, description) VALUES
('running', 'fr', 'Course à pied',
 'Le bon équipement pour chaque foulée. Chaussures, textile et accessoires pour courir plus loin, à votre rythme.'),
('running', 'en', 'Running',
 'The right gear for every stride. Shoes, clothing and accessories to run further, at your own pace.'),
('football', 'fr', 'Football',
 'Du terrain synthétique au gazon, tout pour jouer : chaussures, ballons et textile pour toute l''équipe.'),
('football', 'en', 'Football',
 'From artificial turf to grass, everything to play: boots, balls and clothing for the whole team.'),
('cycling', 'fr', 'Cyclisme',
 'Sur route ou en ville, roulez en sécurité : vélos, casques et équipements pour toutes vos sorties.'),
('cycling', 'en', 'Cycling',
 'On the road or in town, ride safely: bikes, helmets and gear for every ride.')
ON CONFLICT (sport_id, locale) DO NOTHING;

INSERT INTO product_type (id, position) VALUES
('shoes', 1),
('clothing', 2),
('accessories', 3),
('balls', 4),
('bikes', 5),
('helmets', 6),
('gear', 7)
ON CONFLICT (id) DO NOTHING;

INSERT INTO product_type_translation (type_id, locale, name) VALUES
('shoes', 'fr', 'Chaussures'),
('shoes', 'en', 'Shoes'),
('clothing', 'fr', 'Textile'),
('clothing', 'en', 'Clothing'),
('accessories', 'fr', 'Accessoires'),
('accessories', 'en', 'Accessories'),
('balls', 'fr', 'Ballons'),
('balls', 'en', 'Balls'),
('bikes', 'fr', 'Vélos'),
('bikes', 'en', 'Bikes'),
('helmets', 'fr', 'Casques'),
('helmets', 'en', 'Helmets'),
('gear', 'fr', 'Équipements'),
('gear', 'en', 'Gear')
ON CONFLICT (type_id, locale) DO NOTHING;

INSERT INTO product (id, brand, sport_id, type_id, price, old_price, image, position) VALUES
('pace-500', 'Élan Running', 'running', 'shoes', 89.99, 109.99, '/images/products/pace-500.jpg', 1),
('flow-700', 'Élan Running', 'running', 'shoes', 99.99, 119.99, '/images/products/flow-700.jpg', 2),
('air-100', 'Élan Running', 'running', 'clothing', 19.99, NULL, '/images/products/air-100.jpg', 3),
('light-500', 'Élan Running', 'running', 'clothing', 24.99, NULL, '/images/products/light-500.jpg', 4),
('bottle-500', 'Élan Running', 'running', 'accessories', 12.99, NULL, '/images/products/bottle-500.jpg', 5),
('gps-900', 'Élan Connect', 'running', 'accessories', 129.99, 149.99, '/images/products/gps-900.jpg', 6),
('strike-900', 'Élan Football', 'football', 'shoes', 69.99, NULL, '/images/products/strike-900.jpg', 7),
('agility-500', 'Élan Football', 'football', 'shoes', 34.99, 39.99, '/images/products/agility-500.jpg', 8),
('match-500', 'Élan Football', 'football', 'balls', 24.99, 29.99, '/images/products/match-500.jpg', 9),
('training-100', 'Élan Football', 'football', 'balls', 9.99, NULL, '/images/products/training-100.jpg', 10),
('jersey-500', 'Élan Football', 'football', 'clothing', 19.99, NULL, '/images/products/jersey-500.jpg', 11),
('socks-100', 'Élan Football', 'football', 'clothing', 6.99, NULL, '/images/products/socks-100.jpg', 12),
('strada-500', 'Élan Vélo', 'cycling', 'bikes', 699.99, 799.99, '/images/products/strada-500.jpg', 13),
('urban-100', 'Élan Vélo', 'cycling', 'bikes', 329.99, NULL, '/images/products/urban-100.jpg', 14),
('aero-700', 'Élan Vélo', 'cycling', 'helmets', 79.99, 99.99, '/images/products/aero-700.jpg', 15),
('kid-500', 'Élan Vélo', 'cycling', 'helmets', 24.99, NULL, '/images/products/kid-500.jpg', 16),
('rain-500', 'Élan Vélo', 'cycling', 'gear', 59.99, NULL, '/images/products/rain-500.jpg', 17),
('gloves-500', 'Élan Vélo', 'cycling', 'gear', 14.99, 17.99, '/images/products/gloves-500.jpg', 18)
ON CONFLICT (id) DO NOTHING;

INSERT INTO product_translation (product_id, locale, name, short_description, description) VALUES
('pace-500', 'fr', 'Chaussures running homme Pace 500', 'Amorti confort · 3 couleurs',
 'Votre alliée pour les sorties régulières sur route. Un amorti généreux, une foulée fluide et un maintien rassurant, du premier au dernier kilomètre.'),
('pace-500', 'en', 'Men''s running shoes Pace 500', 'Comfort cushioning · 3 colours',
 'Your ally for regular runs on the road. Generous cushioning, a smooth stride and reassuring support, from the first kilometre to the last.'),
('flow-700', 'fr', 'Chaussures running femme Flow 700', 'Légèreté · 2 couleurs',
 'Légère et dynamique, la Flow 700 accompagne les coureuses qui veulent gagner en vitesse sans sacrifier le confort.'),
('flow-700', 'en', 'Women''s running shoes Flow 700', 'Lightweight · 2 colours',
 'Light and responsive, the Flow 700 is for runners who want to gain speed without giving up comfort.'),
('air-100', 'fr', 'T-shirt running homme Air 100', 'Respirant · 5 couleurs',
 'Un t-shirt léger qui évacue la transpiration pour rester au sec, même quand le rythme s''accélère.'),
('air-100', 'en', 'Men''s running T-shirt Air 100', 'Breathable · 5 colours',
 'A light T-shirt that wicks away sweat to keep you dry, even when the pace picks up.'),
('light-500', 'fr', 'Short running homme Light 500', 'Poche zippée · 2 couleurs',
 'Un short léger avec slip intégré et poche zippée pour garder vos clés à portée de main.'),
('light-500', 'en', 'Men''s running shorts Light 500', 'Zipped pocket · 2 colours',
 'Light shorts with a built-in brief and a zipped pocket to keep your keys within reach.'),
('bottle-500', 'fr', 'Gourde souple running 500 ml', 'Sans BPA · 500 ml',
 'Une gourde souple qui se compresse à mesure que vous buvez : aucun ballottement pendant la course.'),
('bottle-500', 'en', 'Soft running flask 500 ml', 'BPA-free · 500 ml',
 'A soft flask that shrinks as you drink: no bouncing while you run.'),
('gps-900', 'fr', 'Montre GPS Connect 900', 'GPS intégré · Autonomie 20 h',
 'Allure, distance, fréquence cardiaque : suivez chaque séance et progressez grâce au GPS intégré.'),
('gps-900', 'en', 'GPS watch Connect 900', 'Built-in GPS · 20 h battery life',
 'Pace, distance, heart rate: track every session and improve with the built-in GPS.'),
('strike-900', 'fr', 'Chaussures de football Strike 900 FG', 'Terrain sec · 2 couleurs',
 'Une chaussure de précision pour terrains secs, avec une tige fine pour un toucher de balle optimal.'),
('strike-900', 'en', 'Football boots Strike 900 FG', 'Firm ground · 2 colours',
 'A precision boot for firm ground, with a thin upper for the best touch on the ball.'),
('agility-500', 'fr', 'Chaussures de football enfant Agility 500', 'Terrain sec · Scratch',
 'Une chaussure facile à enfiler grâce à son scratch, pensée pour les jeunes joueurs sur terrain sec.'),
('agility-500', 'en', 'Kids'' football boots Agility 500', 'Firm ground · Rip-tab',
 'A boot that is easy to put on thanks to its rip-tab, designed for young players on firm ground.'),
('match-500', 'fr', 'Ballon de football Match 500 taille 5', 'Cousu machine · Taille 5',
 'Un ballon cousu machine, rond et stable, pour les matchs comme pour les entraînements.'),
('match-500', 'en', 'Football Match 500 size 5', 'Machine-stitched · Size 5',
 'A machine-stitched ball, round and stable, for matches as well as training.'),
('training-100', 'fr', 'Ballon d''entraînement Training 100 taille 5', 'Résistant · Toutes surfaces',
 'Un ballon résistant pour enchaîner les séances d''entraînement sur toutes les surfaces.'),
('training-100', 'en', 'Training football Training 100 size 5', 'Durable · All surfaces',
 'A durable ball for training session after training session on any surface.'),
('jersey-500', 'fr', 'Maillot de football Club 500', 'Respirant · 4 couleurs',
 'Un maillot respirant et léger, idéal pour les matchs et les entraînements en club.'),
('jersey-500', 'en', 'Football shirt Club 500', 'Breathable · 4 colours',
 'A light, breathable shirt, ideal for club matches and training.'),
('socks-100', 'fr', 'Chaussettes de football F100', 'Renforcées · 6 couleurs',
 'Des chaussettes montantes renforcées aux zones d''usure, compatibles avec les protège-tibias.'),
('socks-100', 'en', 'Football socks F100', 'Reinforced · 6 colours',
 'Knee-high socks reinforced where they wear most, compatible with shin pads.'),
('strada-500', 'fr', 'Vélo de route Strada 500', 'Cadre aluminium · 16 vitesses',
 'Un vélo de route en aluminium, léger et polyvalent, pour vos premières longues sorties.'),
('strada-500', 'en', 'Road bike Strada 500', 'Aluminium frame · 16 speeds',
 'A light and versatile aluminium road bike for your first long rides.'),
('urban-100', 'fr', 'Vélo de ville Urban 100', 'Panier · Éclairage intégré',
 'Un vélo de ville confortable avec panier et éclairage intégré pour vos trajets du quotidien.'),
('urban-100', 'en', 'City bike Urban 100', 'Basket · Built-in lights',
 'A comfortable city bike with a basket and built-in lights for your daily trips.'),
('aero-700', 'fr', 'Casque vélo route Aero 700', 'Ventilé · 3 tailles',
 'Un casque route léger et bien ventilé, avec molette de réglage pour un maintien précis.'),
('aero-700', 'en', 'Road cycling helmet Aero 700', 'Ventilated · 3 sizes',
 'A light, well-ventilated road helmet with an adjustment dial for a precise fit.'),
('kid-500', 'fr', 'Casque vélo enfant Kid 500', 'Réglable · 2 tailles',
 'Un casque enfant réglable et bien visible pour rouler en sécurité dès les premiers tours de roue.'),
('kid-500', 'en', 'Kids'' cycling helmet Kid 500', 'Adjustable · 2 sizes',
 'An adjustable, highly visible children''s helmet for riding safely from the very first turns of the wheel.'),
('rain-500', 'fr', 'Veste de pluie vélo Rain 500', 'Imperméable · Respirante',
 'Une veste imperméable et respirante qui se range dans sa poche, pour ne jamais être surpris par la pluie.'),
('rain-500', 'en', 'Cycling rain jacket Rain 500', 'Waterproof · Breathable',
 'A waterproof, breathable jacket that packs into its own pocket, so the rain never catches you out.'),
('gloves-500', 'fr', 'Gants vélo Road 500', 'Rembourrés · Mitaines',
 'Des mitaines rembourrées qui absorbent les vibrations et protègent vos mains en cas de chute.'),
('gloves-500', 'en', 'Cycling gloves Road 500', 'Padded · Fingerless',
 'Padded fingerless gloves that absorb vibrations and protect your hands if you fall.')
ON CONFLICT (product_id, locale) DO NOTHING;

INSERT INTO product_size (product_id, position, size)
SELECT p.id, s.position - 1, s.size
FROM product p
CROSS JOIN LATERAL unnest(
    CASE
        WHEN p.id IN ('pace-500', 'flow-700', 'strike-900') THEN ARRAY['39', '40', '41', '42', '43', '44', '45', '46']
        WHEN p.id = 'agility-500' THEN ARRAY['30', '31', '32', '33', '34', '35', '36', '37', '38']
        WHEN p.id IN ('air-100', 'light-500', 'jersey-500', 'rain-500') THEN ARRAY['XS', 'S', 'M', 'L', 'XL']
        WHEN p.id = 'socks-100' THEN ARRAY['35-38', '39-42', '43-46']
        WHEN p.id IN ('strada-500', 'urban-100', 'aero-700') THEN ARRAY['S', 'M', 'L']
        WHEN p.id = 'kid-500' THEN ARRAY['XS', 'S']
        WHEN p.id = 'gloves-500' THEN ARRAY['S', 'M', 'L', 'XL']
        ELSE ARRAY[]::varchar[]
    END) WITH ORDINALITY AS s(size, position)
ON CONFLICT DO NOTHING;

INSERT INTO "user" (email, password, first_name, last_name, newsletter, phone, address, address_complement, postal_code, city, country,
                    created_at, account_non_expired, account_non_locked, credentials_non_expired, enabled) VALUES
('camille.martin@example.com', '$argon2id$v=19$m=16384,t=2,p=1$SKCD4opYq327XFP7W30yPQ$evhnONs9UMyJQ294kQIJMKMkNLHv8I43XExxGAkvSl0', 'Camille', 'Martin', true,
 '0470123456', 'Rue de Bruxelles 61', NULL, '5000', 'Namur', 'Belgique', DATE '2025-03-12', true, true, true, true),
('lucas.dubois@example.com', '$argon2id$v=19$m=16384,t=2,p=1$SKCD4opYq327XFP7W30yPQ$evhnONs9UMyJQ294kQIJMKMkNLHv8I43XExxGAkvSl0', 'Lucas', 'Dubois', false,
 '0485654321', 'Avenue de la Gare 12', 'Boîte 3', '4000', 'Liège', 'Belgique', DATE '2025-09-02', true, true, true, true)
ON CONFLICT (email) DO NOTHING;

INSERT INTO authority (name)
SELECT role FROM (VALUES ('ROLE_USER'), ('ROLE_ADMIN')) AS roles(role)
WHERE NOT EXISTS (SELECT 1 FROM authority a WHERE a.name = roles.role);

INSERT INTO user_authority (user_email, authority_id)
SELECT u.email, a.id
FROM "user" u
JOIN authority a ON a.name = 'ROLE_USER'
WHERE u.email IN ('camille.martin@example.com', 'lucas.dubois@example.com')
  AND NOT EXISTS (SELECT 1 FROM user_authority ua WHERE ua.user_email = u.email AND ua.authority_id = a.id);
