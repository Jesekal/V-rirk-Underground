Vörirk underground:
2d-spel där spelaren navigerar mellan rum och besegrar fiender och samlar powerups.
Spelet startas genom att köra main-filen

Funktioner:
- Spelaren kan röra sig inom rummets ramar och skjuta projektiler.
- Fiender jagar spelaren och skadar spelaren.
- Rummen håller koll på allt som händer i sig själv.
- En entitetsfabrik skapar olika objekt i spelet.

Katalogstruktur:
/game
│-- /entities        # Spelare, fiender, projektiler
│-- /factory         # Skapar entiteter
│-- /world           # Rummen och deras hantering
│-- /ui              # Gränssnitt
│-- /main            # Startar upp spelet
│-- /util            # Hjälpklasser
│-- README.md        # Dokumentation

TODO:
