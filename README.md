# cONTR — Minecraft 1.20.1 Forge

A small contraband-business progression mod. The forbidden goods are ordinary consumer products: burgers, juice, energy drinks, instant noodles, snacks, cocktails and similar goods.

## Gameplay loop
1. On first login, the player receives 250 starting cash.
2. Use `/contrab shop` to view supplies and equipment, then `/contrab buy <item>` to purchase ingredients.
3. Craft tools and ingredients normally, or brew special products in a **water-filled vanilla cauldron**:
   - Cherry + sugar + empty bottle (cherry in hand) → juice.
   - Orange + sugar + empty bottle (orange in hand) → fresh juice.
   - Coffee beans + milk bottle + sugar + kettle (beans in hand) → coffee.
   - Flour + sausage + milk bottle + cooking pot (flour in hand) → burger.
   - Juice + coffee + sugar + kettle (juice in hand) → energy drink.
   - Marshmallow + chocolate + cooking pot (marshmallow in hand) → cocktail.
4. Hold a contraband item, crouch, and right-click a barrel or the cONTR Smuggler Barrel to sell the entire stack.
5. Hold a Flavor Additive in the main hand and a contraband product in the offhand, then right-click to add it. The product sells for 25% more, but adds extra heat.
6. Craft the Secret Cache with 3 diamonds, 6 gold ingots and a chest; it opens a separate hidden 27-slot inventory.
7. Use `/contrab contract` to accept a bulk order. Complete it through sales for a cash bonus and reputation.
8. Use `/contrab status` to check heat and reputation. Heat cools down slowly over time; `/contrab cool` spends 80 cash to reduce it by 35.

## Progression
- Orders increase in size as reputation rises.
- New order types unlock at 20 and 40 reputation.
- Cooking Pot unlocks at 10 reputation; Lockpick unlocks at 25.
- High heat can trigger a patrol scare that slows and briefly darkens the player.

## Build
Requires Java 17. Run `gradle build`; the compiled mod is in `build/libs/`.
GitHub Actions also builds the JAR and uploads it as the `cONTR-1.20.1-forge` artifact.
