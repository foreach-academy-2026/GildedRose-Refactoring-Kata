package com.gildedrose;

/**
 * Backstage passes (sellIn lu au début de la journée) :
 * +1 au-delà de 10 jours, +2 de 10 à 6 jours, +3 de 5 à 1 jour, 0 après le concert.
 */
class BackstagePassUpdater extends AbstractItemUpdater {

    @Override
    public void update(Item item) {
        increaseQuality(item, qualityGain(item.sellIn));
        decreaseSellIn(item);
        if (isExpired(item)) {
            item.quality = MIN_QUALITY;
        }
    }

    private int qualityGain(int daysBeforeConcert) {
        if (daysBeforeConcert <= 5) {
            return 3;
        }
        if (daysBeforeConcert <= 10) {
            return 2;
        }
        return 1;
    }
}
