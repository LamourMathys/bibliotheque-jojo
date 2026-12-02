CREATE TABLE IF NOT EXISTS livres (
    id BIGSERIAL PRIMARY KEY,
    titre TEXT NOT NULL,
    slug TEXT NOT NULL UNIQUE,
    auteur TEXT NOT NULL,
    annee_parution INTEGER,
    resume TEXT,
    image TEXT
);

INSERT INTO livres (titre, slug, auteur, annee_parution, resume, image) VALUES
(
    'Jojo Bizzare Adventure: Phantom Blood',
    'JJBA1',
    'Hirohiko Araki',
    1987,
    'Combat contre un membre de la famille vampirique',
    'JJBA1.webp'
),
(
    'Jojo Bizzare Adventure: Battle Tendency',
    'JJBA2',
    'Hirohiko Araki',
    1987,
    'Affrontement contre la forme de vie parfaite.',
    'JJBA2.webp'
),
(
    'Jojo Bizzare Adventure: Stardust Crusaders',
    'JJBA3',
    'Hirohiko Araki',
    1989,
    'Retour du membre de la famille vampirique maintenant capable de bouleverser le temps',
    'JJBA3.webp'
),
(
    'Jojo Bizzare Adventure: Diamond Is Unbreakable',
    'JJBA4',
    'Hirohiko Araki',
    1992,
    'Enquete sur un tueur en série explosif capable de retourner en arriere.',
    'JJBA4.webp'
),
(
    'Jojo Bizzare Adventure: Golden Wind',
    'JJBA5',
    'Hirohiko Araki',
    1994,
    'Le fils illégitime du vampire capable de boulverser le temps, lui meme capable dalterer la causalité.',
    'JJBA5.webp'
),
(
    'Jojo Bizzare Adventure: Stone Ocean',
    'JJBA6',
    'Hirohiko Araki',
    1998,
    'la fille du principale adversaire du membre de la famille vampirique dont laventure tient sur un fil contre un potentiel reset.',
    'JJBA6.webp'
)
ON CONFLICT (slug) DO NOTHING;