<?php

declare(strict_types=1);

namespace Tests;

use GildedRose\GildedRose;
use GildedRose\Item;
use PHPUnit\Framework\TestCase;

class GildedRoseTest extends TestCase
{
    // --- Article normal ---

    public function testNormalItemSellInDecreasesByOne(): void
    {
        $item = $this->updateOneDay(new Item('Normal item', 10, 20));

        $this->assertSame(9, $item->sellIn);
    }

    public function testNormalItemQualityDecreasesByOne(): void
    {
        $item = $this->updateOneDay(new Item('Normal item', 10, 20));

        $this->assertSame(19, $item->quality);
    }

    public function testNormalItemQualityDecreasesTwiceAsFastOnceExpired(): void
    {
        $item = $this->updateOneDay(new Item('Normal item', 0, 20));

        $this->assertSame(18, $item->quality);
    }

    public function testNormalItemQualityIsNeverNegative(): void
    {
        $item = $this->updateOneDay(new Item('Normal item', 10, 0));

        $this->assertSame(0, $item->quality);
    }

    public function testExpiredNormalItemQualityIsNeverNegative(): void
    {
        $item = $this->updateOneDay(new Item('Normal item', 0, 1));

        $this->assertSame(0, $item->quality);
    }

    // --- Aged Brie ---

    public function testAgedBrieSellInDecreasesByOne(): void
    {
        $item = $this->updateOneDay(new Item('Aged Brie', 10, 20));

        $this->assertSame(9, $item->sellIn);
    }

    public function testAgedBrieQualityIncreasesByOne(): void
    {
        $item = $this->updateOneDay(new Item('Aged Brie', 10, 20));

        $this->assertSame(21, $item->quality);
    }

    public function testAgedBrieQualityIncreasesTwiceAsFastOnceExpired(): void
    {
        $item = $this->updateOneDay(new Item('Aged Brie', 0, 20));

        $this->assertSame(22, $item->quality);
    }

    public function testAgedBrieQualityIsNeverMoreThanFifty(): void
    {
        $item = $this->updateOneDay(new Item('Aged Brie', 10, 50));

        $this->assertSame(50, $item->quality);
    }

    public function testExpiredAgedBrieQualityIsNeverMoreThanFifty(): void
    {
        $item = $this->updateOneDay(new Item('Aged Brie', 0, 49));

        $this->assertSame(50, $item->quality);
    }

    // --- Sulfuras ---

    public function testSulfurasSellInNeverChanges(): void
    {
        $item = $this->updateOneDay(new Item('Sulfuras, Hand of Ragnaros', 10, 80));

        $this->assertSame(10, $item->sellIn);
    }

    public function testSulfurasQualityNeverChanges(): void
    {
        $item = $this->updateOneDay(new Item('Sulfuras, Hand of Ragnaros', 10, 80));

        $this->assertSame(80, $item->quality);
    }

    public function testExpiredSulfurasQualityNeverChanges(): void
    {
        $item = $this->updateOneDay(new Item('Sulfuras, Hand of Ragnaros', -1, 80));

        $this->assertSame(80, $item->quality);
    }

    // --- Backstage passes ---

    private const BACKSTAGE = 'Backstage passes to a TAFKAL80ETC concert';

    public function testBackstageSellInDecreasesByOne(): void
    {
        $item = $this->updateOneDay(new Item(self::BACKSTAGE, 15, 20));

        $this->assertSame(14, $item->sellIn);
    }

    public function testBackstageQualityIncreasesByOneWhenMoreThanTenDaysLeft(): void
    {
        $item = $this->updateOneDay(new Item(self::BACKSTAGE, 11, 20));

        $this->assertSame(21, $item->quality);
    }

    public function testBackstageQualityIncreasesByTwoWhenTenDaysLeft(): void
    {
        $item = $this->updateOneDay(new Item(self::BACKSTAGE, 10, 20));

        $this->assertSame(22, $item->quality);
    }

    public function testBackstageQualityIncreasesByTwoWhenSixDaysLeft(): void
    {
        $item = $this->updateOneDay(new Item(self::BACKSTAGE, 6, 20));

        $this->assertSame(22, $item->quality);
    }

    public function testBackstageQualityIncreasesByThreeWhenFiveDaysLeft(): void
    {
        $item = $this->updateOneDay(new Item(self::BACKSTAGE, 5, 20));

        $this->assertSame(23, $item->quality);
    }

    public function testBackstageQualityIncreasesByThreeOnLastDay(): void
    {
        $item = $this->updateOneDay(new Item(self::BACKSTAGE, 1, 20));

        $this->assertSame(23, $item->quality);
    }

    public function testBackstageQualityDropsToZeroAfterConcert(): void
    {
        $item = $this->updateOneDay(new Item(self::BACKSTAGE, 0, 20));

        $this->assertSame(0, $item->quality);
    }

    public function testBackstageQualityIsNeverMoreThanFifty(): void
    {
        $item = $this->updateOneDay(new Item(self::BACKSTAGE, 5, 49));

        $this->assertSame(50, $item->quality);
    }

    private function updateOneDay(Item $item): Item
    {
        $gildedRose = new GildedRose([$item]);
        $gildedRose->updateQuality();

        return $item;
    }
}
