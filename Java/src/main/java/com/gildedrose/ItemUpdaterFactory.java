package com.gildedrose;

/**
 * Factory : le SEUL endroit du code qui connaît les noms des articles.
 * Ajouter un type d'article = créer une stratégie + ajouter une ligne ici.
 */
final class ItemUpdaterFactory {

    static final String AGED_BRIE = "Aged Brie";
    static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    static final String CONJURED_PREFIX = "Conjured";

    private ItemUpdaterFactory() {
    }

    static ItemUpdater forItem(Item item) {
        if (item.name.startsWith(CONJURED_PREFIX)) {
            return new ConjuredItemUpdater();
        }
        switch (item.name) {
            case AGED_BRIE:
                return new AgedBrieUpdater();
            case SULFURAS:
                return new SulfurasUpdater();
            case BACKSTAGE_PASSES:
                return new BackstagePassUpdater();
            default:
                return new NormalItemUpdater();
        }
    }
}
