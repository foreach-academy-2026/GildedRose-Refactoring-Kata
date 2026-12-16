package com.gildedrose;

/**
 * Outils communs aux stratégies : les bornes de qualité (0 et 50)
 * sont écrites à un seul endroit.
 */
abstract class AbstractItemUpdater implements ItemUpdater {

    static final int MIN_QUALITY = 0;
    static final int MAX_QUALITY = 50;

    protected void decreaseSellIn(Item item) {
        item.sellIn = item.sellIn - 1;
    }

    protected boolean isExpired(Item item) {
        return item.sellIn < 0;
    }

    protected void increaseQuality(Item item, int amount) {
        if (item.quality < MAX_QUALITY) {
            item.quality = Math.min(MAX_QUALITY, item.quality + amount);
        }
    }

    protected void decreaseQuality(Item item, int amount) {
        if (item.quality > MIN_QUALITY) {
            item.quality = Math.max(MIN_QUALITY, item.quality - amount);
        }
    }
}
