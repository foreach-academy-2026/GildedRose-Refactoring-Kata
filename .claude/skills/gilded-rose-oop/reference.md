# Reference implementation

Verified target state (Java 8, package `com.gildedrose`, files in `Java/src/main/java/com/gildedrose/`).
`Item.java` is unchanged. With the characterization tests, these files pass 25 tests.

## QualityItem.java

```java
package com.gildedrose;

interface QualityItem {

    int sellIn();

    boolean isExpired();

    void increaseQuality(int amount);

    void decreaseQuality(int amount);

    void dropQualityToZero();

    void decreaseSellIn();
}
```

## ItemAdapter.java

```java
package com.gildedrose;

class ItemAdapter implements QualityItem {
    private static final int MIN_QUALITY = 0;
    private static final int MAX_QUALITY = 50;

    private final Item item;

    ItemAdapter(Item item) {
        this.item = item;
    }

    @Override
    public int sellIn() {
        return item.sellIn;
    }

    @Override
    public boolean isExpired() {
        return item.sellIn < 0;
    }

    @Override
    public void increaseQuality(int amount) {
        // Quality above the max is left as is, like the legacy code did.
        if (item.quality < MAX_QUALITY) {
            item.quality = Math.min(MAX_QUALITY, item.quality + amount);
        }
    }

    @Override
    public void decreaseQuality(int amount) {
        item.quality = Math.max(MIN_QUALITY, item.quality - amount);
    }

    @Override
    public void dropQualityToZero() {
        item.quality = MIN_QUALITY;
    }

    @Override
    public void decreaseSellIn() {
        item.sellIn = item.sellIn - 1;
    }
}
```

## ItemUpdater.java

```java
package com.gildedrose;

interface ItemUpdater {

    void update(QualityItem item);
}
```

## StandardItemUpdater.java

```java
package com.gildedrose;

enum StandardItemUpdater implements ItemUpdater {
    INSTANCE;

    @Override
    public void update(QualityItem item) {
        item.decreaseQuality(1);
        item.decreaseSellIn();
        if (item.isExpired()) {
            item.decreaseQuality(1);
        }
    }
}
```

## AgedBrieUpdater.java

```java
package com.gildedrose;

enum AgedBrieUpdater implements ItemUpdater {
    INSTANCE;

    @Override
    public void update(QualityItem item) {
        item.increaseQuality(1);
        item.decreaseSellIn();
        if (item.isExpired()) {
            item.increaseQuality(1);
        }
    }
}
```

## BackstagePassUpdater.java

```java
package com.gildedrose;

enum BackstagePassUpdater implements ItemUpdater {
    INSTANCE;

    @Override
    public void update(QualityItem item) {
        item.increaseQuality(qualityIncrease(item.sellIn()));
        item.decreaseSellIn();
        if (item.isExpired()) {
            item.dropQualityToZero();
        }
    }

    private int qualityIncrease(int daysBeforeConcert) {
        if (daysBeforeConcert <= 5) {
            return 3;
        }
        if (daysBeforeConcert <= 10) {
            return 2;
        }
        return 1;
    }
}
```

## LegendaryItemUpdater.java

```java
package com.gildedrose;

enum LegendaryItemUpdater implements ItemUpdater {
    INSTANCE;

    @Override
    public void update(QualityItem item) {
        // Legendary items never change.
    }
}
```

## DoubleDegradationItem.java

```java
package com.gildedrose;

class DoubleDegradationItem implements QualityItem {
    private final QualityItem wrapped;

    DoubleDegradationItem(QualityItem wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public int sellIn() {
        return wrapped.sellIn();
    }

    @Override
    public boolean isExpired() {
        return wrapped.isExpired();
    }

    @Override
    public void increaseQuality(int amount) {
        wrapped.increaseQuality(amount);
    }

    @Override
    public void decreaseQuality(int amount) {
        wrapped.decreaseQuality(amount * 2);
    }

    @Override
    public void dropQualityToZero() {
        wrapped.dropQualityToZero();
    }

    @Override
    public void decreaseSellIn() {
        wrapped.decreaseSellIn();
    }
}
```

## ConjuredItemUpdater.java

```java
package com.gildedrose;

enum ConjuredItemUpdater implements ItemUpdater {
    INSTANCE;

    @Override
    public void update(QualityItem item) {
        StandardItemUpdater.INSTANCE.update(new DoubleDegradationItem(item));
    }
}
```

## ItemUpdaterFactory.java

```java
package com.gildedrose;

final class ItemUpdaterFactory {
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED_PREFIX = "Conjured";

    private ItemUpdaterFactory() {
    }

    static ItemUpdater forItemNamed(String name) {
        if (name.equals(SULFURAS)) {
            return LegendaryItemUpdater.INSTANCE;
        }
        if (name.equals(AGED_BRIE)) {
            return AgedBrieUpdater.INSTANCE;
        }
        if (name.equals(BACKSTAGE_PASSES)) {
            return BackstagePassUpdater.INSTANCE;
        }
        if (name.startsWith(CONJURED_PREFIX)) {
            return ConjuredItemUpdater.INSTANCE;
        }
        return StandardItemUpdater.INSTANCE;
    }
}
```

## ItemUpdateListener.java

```java
package com.gildedrose;

interface ItemUpdateListener {

    void onItemUpdated(Item item);
}
```

## GildedRose.java

```java
package com.gildedrose;

import java.util.ArrayList;
import java.util.List;

class GildedRose {
    Item[] items;
    private final List<ItemUpdateListener> listeners = new ArrayList<>();

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void addListener(ItemUpdateListener listener) {
        listeners.add(listener);
    }

    public void updateQuality() {
        for (Item item : items) {
            ItemUpdaterFactory.forItemNamed(item.name).update(new ItemAdapter(item));
            notifyListeners(item);
        }
    }

    private void notifyListeners(Item item) {
        for (ItemUpdateListener listener : listeners) {
            listener.onItemUpdated(item);
        }
    }
}
```

## Tests to add to `GildedRoseTest`

Constant `CONJURED = "Conjured Mana Cake"`, imports `java.util.ArrayList` and `java.util.List`.

```java
    @Test
    void conjuredItemQualityDecreasesByTwoBeforeSellDate() {
        Item item = new Item(CONJURED, 3, 6);

        updateQuality(item);

        assertEquals(4, item.quality);
    }

    @Test
    void conjuredItemQualityDecreasesByFourOnceSellDateHasPassed() {
        Item item = new Item(CONJURED, 0, 10);

        updateQuality(item);

        assertEquals(6, item.quality);
    }

    @Test
    void conjuredItemQualityIsNeverNegative() {
        Item item = new Item(CONJURED, 0, 3);

        updateQuality(item);

        assertEquals(0, item.quality);
    }

    @Test
    void listenersAreNotifiedOfEachUpdatedItem() {
        Item item = new Item(NORMAL_ITEM, 10, 20);
        GildedRose app = new GildedRose(new Item[] { item });
        List<Item> notifiedItems = new ArrayList<>();
        app.addListener(notifiedItems::add);

        app.updateQuality();

        assertEquals(1, notifiedItems.size());
    }

```
