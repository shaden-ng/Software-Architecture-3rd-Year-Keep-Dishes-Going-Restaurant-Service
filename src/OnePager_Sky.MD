# One Pager: Spring ApplicationEvents

## Inleiding
Binnen het KDG-platform werken verschillende services samen: restaurant, order en delivery. RabbitMQ gebruiken we al om berichten tussen services te sturen, bijvoorbeeld bij het ophalen van restaurants bij de order service. Binnen één service kunnen Spring ApplicationEvents helpen om onderdelen van de code beter los te koppelen en overzichtelijker te maken.

## Wat zijn Spring ApplicationEvents?
Spring ApplicationEvents zijn berichten binnen dezelfde service. Een onderdeel kan een event sturen met `publishEvent()` en andere onderdelen kunnen erop reageren met een `@EventListener`. Zo hoeven de onderdelen elkaar niet direct aan te spreken.

## Voordelen voor KDG

1. **Losse koppeling**  
   Onderdelen van een service hoeven elkaar niet direct te kennen. Bijvoorbeeld: als een bestelling wordt geplaatst, kan een `OrderPlacedEvent` worden verstuurd. Andere onderdelen, zoals een prijsberekening of notificaties, kunnen hierop reageren zonder de `OrderService` aan te passen.

2. **Helpt bij complexe workflows**  
   Stappen zoals controleren van gerechten, openingsuren of voorraad kunnen opgesplitst worden in meerdere events. Zo blijft de code overzichtelijk en makkelijker te testen.

3. **Makkelijk te testen**  
   Events kunnen eenvoudig nagebootst worden in unit tests. Je kunt bijvoorbeeld een `OrderAcceptedEvent` testen zonder dat RabbitMQ aanstaat.

4. **Consistente logging**  
   Event listeners kunnen loggen of bijhouden wat er gebeurt, bijvoorbeeld bij `OrderPlaced` of `OrderDelivered`, zonder dat de kernlogica rommelig wordt.

## Nadelen en aandachtspunten

1. **Werkt alleen binnen dezelfde service**  
   ApplicationEvents werken lokaal. Voor berichten tussen services heb je nog steeds RabbitMQ of HTTP nodig.

2. **Verborgen afhankelijkheden**  
   Events worden automatisch afgehandeld, dus het kan lastig zijn om te zien wat er precies gebeurt. Goede documentatie is belangrijk.

3. **Geen vaste volgorde**  
   Events kunnen in willekeurige volgorde worden uitgevoerd. Als volgorde belangrijk is, moet je dit zelf regelen.

## Conclusie
Spring ApplicationEvents maken de code binnen een service van dit project overzichtelijker, beter testbaar en losser gekoppeld. Ze helpen om interne workflows netjes te organiseren. Voor communicatie tussen services blijft RabbitMQ nodig, maar binnen een service zorgt het gebruik van events voor een sterkere en onderhoudsvriendelijkere architectuur.
