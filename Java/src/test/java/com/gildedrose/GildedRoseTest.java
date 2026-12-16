package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    private static final String NORMAL_ITEM = "+5 Dexterity Vest";
    private static final String AGED_BRIE = "Aged Brie";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";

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

    @Test
    void sulfurasSellInNeverChanges() {
        Item item = new Item(SULFURAS, 0, 80);

        updateQuality(item);

        assertEquals(0, item.sellIn);
    }

    @Test
    void sulfurasQualityNeverChanges() {
        Item item = new Item(SULFURAS, 0, 80);

        updateQuality(item);

        assertEquals(80, item.quality);
    }

    @Test
    void expiredSulfurasQualityNeverChanges() {
        Item item = new Item(SULFURAS, -1, 80);

        updateQuality(item);

        assertEquals(80, item.quality);
    }

    @Test
    void backstagePassesSellInDecreasesByOne() {
        Item item = new Item(BACKSTAGE_PASSES, 15, 20);

        updateQuality(item);

        assertEquals(14, item.sellIn);
    }

    @Test
    void backstagePassesQualityIncreasesByOneWhenMoreThanTenDaysLeft() {
        Item item = new Item(BACKSTAGE_PASSES, 11, 20);

        updateQuality(item);

        assertEquals(21, item.quality);
    }

    @Test
    void backstagePassesQualityIncreasesByTwoWhenTenDaysLeft() {
        Item item = new Item(BACKSTAGE_PASSES, 10, 20);

        updateQuality(item);

        assertEquals(22, item.quality);
    }

    @Test
    void backstagePassesQualityIncreasesByTwoWhenSixDaysLeft() {
        Item item = new Item(BACKSTAGE_PASSES, 6, 20);

        updateQuality(item);

        assertEquals(22, item.quality);
    }

    @Test
    void backstagePassesQualityIncreasesByThreeWhenFiveDaysLeft() {
        Item item = new Item(BACKSTAGE_PASSES, 5, 20);

        updateQuality(item);

        assertEquals(23, item.quality);
    }

    @Test
    void backstagePassesQualityIncreasesByThreeOnLastDay() {
        Item item = new Item(BACKSTAGE_PASSES, 1, 20);

        updateQuality(item);

        assertEquals(23, item.quality);
    }

    @Test
    void backstagePassesQualityDropsToZeroAfterConcert() {
        Item item = new Item(BACKSTAGE_PASSES, 0, 20);

        updateQuality(item);

        assertEquals(0, item.quality);
    }

    @Test
    void backstagePassesQualityNeverExceedsFifty() {
        Item item = new Item(BACKSTAGE_PASSES, 5, 49);

        updateQuality(item);

        assertEquals(50, item.quality);
    }

    private static void updateQuality(Item item) {
        new GildedRose(new Item[] { item }).updateQuality();
    }
}
