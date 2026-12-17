package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    @Test
    void updateQuality_decreasesNormalItemQualityAndSellIn() {
        Item item = new Item("foo", 10, 20);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();
        
        assertEquals(9, item.sellIn);
        assertEquals(19, item.quality);
    }

    @Test
    void updateQuality_doesNotLetNormalItemQualityFallBelowZero() {
        Item item = new Item("foo", 5, 0);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(4, item.sellIn);
        assertEquals(0, item.quality);
    }

    @Test
    void updateQuality_decreasesNormalItemTwiceAfterSellIn() {
        Item item = new Item("foo", 0, 20);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(-1, item.sellIn);
        assertEquals(18, item.quality);
    }

    @Test
    void updateQuality_increasesAgedBrieQuality() {
        Item item = new Item("Aged Brie", 10, 20);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(9, item.sellIn);
        assertEquals(21, item.quality);
    }

    @Test
    void updateQuality_doesNotLetNormalItemQualityFallBelowZeroAfterSellIn() {
        Item item = new Item("foo", 0, 1);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(-1, item.sellIn);
        assertEquals(0, item.quality);
    }

    @Test
    void updateQuality_increasesAgedBrieTwiceAfterSellIn() {
        Item item = new Item("Aged Brie", 0, 20);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(-1, item.sellIn);
        assertEquals(22, item.quality);
    }

    @Test
    void updateQuality_doesNotIncreaseAgedBrieAboveFifty() {
        Item item = new Item("Aged Brie", 10, 50);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(9, item.sellIn);
        assertEquals(50, item.quality);
    }

    @Test
    void updateQuality_doesNotChangeSulfuras() {
        Item item = new Item("Sulfuras, Hand of Ragnaros", 0, 80);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(0, item.sellIn);
        assertEquals(80, item.quality);
    }

    @Test
    void updateQuality_increasesBackstagePassByOneWhenMoreThanTenDaysRemain() {
        Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 11, 20);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(10, item.sellIn);
        assertEquals(21, item.quality);
    }

    @Test
    void updateQuality_increasesBackstagePassByTwoWhenTenDaysRemain() {
        Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 10, 20);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(9, item.sellIn);
        assertEquals(22, item.quality);
    }

    @Test
    void updateQuality_increasesBackstagePassByThreeWhenFiveDaysRemain() {
        Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 5, 20);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(4, item.sellIn);
        assertEquals(23, item.quality);
    }

    @Test
    void updateQuality_dropsBackstagePassQualityToZeroAfterConcert() {
        Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 0, 20);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(-1, item.sellIn);
        assertEquals(0, item.quality);
    }

    @Test
    void updateQuality_doesNotIncreaseBackstagePassAboveFifty() {
        Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 5, 49);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(4, item.sellIn);
        assertEquals(50, item.quality);
    }

    @Test
    void updateQuality_decreasesNormalItemByOneWhenOneDayRemains() {
        Item item = new Item("foo", 1, 20);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(0, item.sellIn);
        assertEquals(19, item.quality);
    }

    @Test
    void updateQuality_increasesAgedBrieByOneWhenOneDayRemains() {
        Item item = new Item("Aged Brie", 1, 20);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(0, item.sellIn);
        assertEquals(21, item.quality);
    }

    @Test
    void updateQuality_capsAgedBrieAtFiftyWhenItExpires() {
        Item item = new Item("Aged Brie", 0, 49);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(-1, item.sellIn);
        assertEquals(50, item.quality);
    }

    @Test
    void updateQuality_doesNotChangeSulfurasWithPositiveSellIn() {
        Item item = new Item("Sulfuras, Hand of Ragnaros", 5, 80);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(5, item.sellIn);
        assertEquals(80, item.quality);
    }

    @Test
    void updateQuality_increasesBackstagePassByTwoWhenSixDaysRemain() {
        Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 6, 20);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(5, item.sellIn);
        assertEquals(22, item.quality);
    }

    @Test
    void updateQuality_capsBackstagePassAtFiftyOnTenDayTier() {
        Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 10, 49);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(9, item.sellIn);
        assertEquals(50, item.quality);
    }

    @Test
    void updateQuality_doesNotIncreaseBackstagePassWhenAlreadyFifty() {
        Item item = new Item("Backstage passes to a TAFKAL80ETC concert", 5, 50);
        GildedRose app = new GildedRose(new Item[] { item });

        app.updateQuality();

        assertEquals(4, item.sellIn);
        assertEquals(50, item.quality);
    }

}
