-- Nettoyage préalable (en option) pour supprimer d'éventuels espaces superflus
-- UPDATE station SET
--   address_line = btrim(address_line),
--   postal_code  = btrim(postal_code),
--   city         = btrim(city),
--   country      = upper(btrim(country));

-- Contrainte unique fonctionnelle (case/space-insensitive)
CREATE UNIQUE INDEX IF NOT EXISTS ux_station_address_unique
ON station (
  lower(btrim(address_line)),
  lower(btrim(postal_code)),
  lower(btrim(city)),
  upper(btrim(country))
);

-- (Optionnel) Unicité par coordonnées à ~1 m près (5 décimales ~1.1 m)
-- Empêche exacts doublons lat/lon si tu veux aussi verrouiller par géo
CREATE UNIQUE INDEX IF NOT EXISTS ux_station_geo_unique
ON station (round(latitude::numeric, 5), round(longitude::numeric, 5))
WHERE latitude IS NOT NULL AND longitude IS NOT NULL;
