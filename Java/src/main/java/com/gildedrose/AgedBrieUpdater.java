package com.gildedrose;

/** Aged Brie : +1 de qualité par jour, +2 une fois périmé (plafond à 50). */
class AgedBrieUpdater extends AbstractItemUpdater {

    @Override
    public void update(Item item) {
        decreaseSellIn(item);
        increaseQuality(item, isExpired(item) ? 2 : 1);
    }
}
