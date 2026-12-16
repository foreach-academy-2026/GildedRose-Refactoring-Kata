---
name: gilded-rose-oop
description: Solve the Java Gilded Rose refactoring kata end to end with OOP, SOLID and classic design patterns (Adapter, Strategy, Singleton, Factory, Decorator, Observer), then add the Conjured items feature in TDD. Use when asked to finish, refactor or extend the Gilded Rose kata in the Java/ folder.
---

# Gilded Rose with OOP, SOLID and design patterns

Turns `Java/src/main/java/com/gildedrose/GildedRose.java` into a small object model where each
item type owns its rules, then adds "Conjured" items. The full, verified target code is in
[reference.md](reference.md).

## Hard constraints

- Never modify `Item.java` (the goblin's class): wrap it instead (Adapter).
- Keep the public API used by `TexttestFixture`: `new GildedRose(Item[])`, the `items` field and
  `updateQuality()`.
- Target Java 8 (`pom.xml`): no `var`, records, switch expressions or `List.of`.
- Behaviour must not change during refactoring. The only intended change is Conjured items.
- Every step ends with all tests green, then gets its own commit (Conventional Commits).

## Prerequisite: the safety net

Characterization tests must exist in `GildedRoseTest` before touching production code. If they are
missing, write them first, one behaviour per test, AAA:

- normal item: sellIn -1; quality -1, -2 once expired; never below 0;
- Aged Brie: quality +1, +2 once expired; never above 50;
- Sulfuras: sellIn and quality never change (quality 80), even expired;
- Backstage passes: +1 at 11 days, +2 at 10 and 6, +3 at 5 and 1, 0 after the concert, max 50.

## Target design

| Pattern | Class(es) | Why it fits here |
|---|---|---|
| Adapter | `QualityItem` (interface), `ItemAdapter` | `Item` cannot change; the adapter gives it a domain API (`increaseQuality`, `isExpired`...) and owns the 0..50 bounds once. |
| Strategy | `ItemUpdater` + one updater per item type | Each type's rule lives in its own class instead of nested `if`s. |
| Singleton | updaters are `enum` with a single `INSTANCE` | Updaters are stateless: one shared, thread-safe instance each. |
| Factory | `ItemUpdaterFactory.forItemNamed(name)` | The only place that maps an item name to its rule. |
| Decorator | `DoubleDegradationItem` wraps a `QualityItem` | Conjured = standard rule applied to an item that degrades twice as fast, with no copied logic. |
| Observer | `ItemUpdateListener`, `GildedRose.addListener` | Extension point (logging, expiry alerts) without changing the update loop. |

Observer is the weakest fit: the kata does not require it. Present it as an extension point and
keep it minimal (no listener by default, so behaviour is unchanged).

SOLID, as it shows in this design:
- **S**: each updater has one reason to change (its item type's rule).
- **O**: a new item type is a new updater + one factory branch; `GildedRose` is untouched.
- **L**: any `ItemUpdater` or `QualityItem` (adapter or decorator) can replace another.
- **I**: `ItemUpdater` has a single method; listeners only get `onItemUpdated`.
- **D**: `GildedRose` and updaters depend on the `ItemUpdater` / `QualityItem` abstractions.

## Steps (one commit each, tests green after each)

1. **Adapter** — add `QualityItem` and `ItemAdapter`; make the existing logic use it.
   `refactor: wrap item in an adapter exposing quality operations`
2. **Strategy + Singleton** — add `ItemUpdater` and the `StandardItemUpdater`, `AgedBrieUpdater`,
   `BackstagePassUpdater`, `LegendaryItemUpdater` enums; `GildedRose` delegates to them.
   `refactor: move each item type rule into its own updater strategy`
3. **Factory** — move the name-to-updater mapping into `ItemUpdaterFactory`; `GildedRose` keeps
   only the loop.
   `refactor: select item updaters through a factory`
4. **Conjured, in TDD** — first the failing tests (-2 before sell date, -4 after, never below 0),
   commit `test: specify conjured items degradation`; then `DoubleDegradationItem`,
   `ConjuredItemUpdater` and the factory branch (`name.startsWith("Conjured")`), remove the
   "does not work properly yet" comment in `TexttestFixture` and regenerate the golden master.
   `feat: support conjured items`
5. **Observer** — test first with a recording listener, then `ItemUpdateListener` and
   `addListener`.
   `feat: notify listeners after each item update`

## Pitfalls

- Backstage thresholds are checked **before** `sellIn` is decreased, expiry **after**.
- An item above 50 (other than Sulfuras) keeps its quality: `increaseQuality` only acts below 50.
  Do not "fix" this with a plain `Math.min`.
- A Conjured item decreases `sellIn` once per day: decorate the item, never run the standard
  updater twice.

## Verification

From `Java/`:

```bash
./mvnw test
java -cp "target/classes;target/test-classes" com.gildedrose.TexttestFixture 30 > /tmp/out.txt
diff <(tr -d '\r' < ../texttests/ThirtyDays/stdout.gr) <(tr -d '\r' < /tmp/out.txt)
```

(On Linux or macOS, use `:` instead of `;` in the classpath.)

- Steps 1 to 3: the diff must be empty.
- Step 4: only `Conjured Mana Cake` lines may differ (2,4 / 1,2 / 0,0 then 0); then overwrite
  `texttests/ThirtyDays/stdout.gr` with the new output.
