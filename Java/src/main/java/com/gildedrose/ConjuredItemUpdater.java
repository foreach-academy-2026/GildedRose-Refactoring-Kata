package com.gildedrose;

/** Conjured : se dégrade deux fois plus vite qu'un article normal (-2, puis -4 une fois périmé). */
class ConjuredItemUpdater extends AbstractItemUpdater {

    @Override
    public void update(Item item) {
        decreaseSellIn(item);
        decreaseQuality(item, isExpired(item) ? 4 : 2);
    }
}
