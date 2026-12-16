package com.gildedrose;

/** Article normal : -1 de qualité par jour, -2 une fois périmé. */
class NormalItemUpdater extends AbstractItemUpdater {

    @Override
    public void update(Item item) {
        decreaseSellIn(item);
        decreaseQuality(item, isExpired(item) ? 2 : 1);
    }
}
