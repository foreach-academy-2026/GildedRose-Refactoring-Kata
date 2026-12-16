package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    private static final String NORMAL_ITEM = "+5 Dexterity Vest";
    private static final String AGED_BRIE = "Aged Brie";

    @Test
    void normalItemSellInDecreasesByOne() {
        Item item = new Item(NORMAL_ITEM, 10, 20);

        updateQuality(item);

        assertEquals(9, item.sellIn);
    }

    @Test
    void normalItemQualityDecreasesByOneBeforeSellDate() {
        Item item = new Item(NORMAL_ITEM, 10, 20);

        updateQuality(item);

        assertEquals(19, item.quality);
    }

    @Test
    void normalItemQualityDecreasesByTwoOnceSellDateHasPassed() {
        Item item = new Item(NORMAL_ITEM, 0, 20);

        updateQuality(item);

        assertEquals(18, item.quality);
    }

    @Test
    void normalItemQualityIsNeverNegative() {
        Item item = new Item(NORMAL_ITEM, 10, 0);

        updateQuality(item);

        assertEquals(0, item.quality);
    }

    @Test
    void expiredNormalItemQualityIsNeverNegative() {
        Item item = new Item(NORMAL_ITEM, 0, 1);

        updateQuality(item);

        assertEquals(0, item.quality);
    }

    @Test
    void agedBrieSellInDecreasesByOne() {
        Item item = new Item(AGED_BRIE, 2, 0);

        updateQuality(item);

        assertEquals(1, item.sellIn);
    }

    @Test
    void agedBrieQualityIncreasesByOneBeforeSellDate() {
        Item item = new Item(AGED_BRIE, 2, 0);

        updateQuality(item);

        assertEquals(1, item.quality);
    }

    @Test
    void agedBrieQualityIncreasesByTwoOnceSellDateHasPassed() {
        Item item = new Item(AGED_BRIE, 0, 10);

        updateQuality(item);

        assertEquals(12, item.quality);
    }

    @Test
    void agedBrieQualityNeverExceedsFifty() {
        Item item = new Item(AGED_BRIE, 2, 50);

        updateQuality(item);

        assertEquals(50, item.quality);
    }

    @Test
    void expiredAgedBrieQualityNeverExceedsFifty() {
        Item item = new Item(AGED_BRIE, 0, 49);

        updateQuality(item);

        assertEquals(50, item.quality);
    }

    private static void updateQuality(Item item) {
        new GildedRose(new Item[] { item }).updateQuality();
    }
}
