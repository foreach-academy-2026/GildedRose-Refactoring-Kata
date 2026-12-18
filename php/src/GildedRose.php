<?php

declare(strict_types=1);

namespace GildedRose;

final class GildedRose
{
    private const AGED_BRIE = 'Aged Brie';

    private const BACKSTAGE_PASSES = 'Backstage passes to a TAFKAL80ETC concert';

    private const SULFURAS = 'Sulfuras, Hand of Ragnaros';

    private const MAX_QUALITY = 50;

    private const MIN_QUALITY = 0;

    private const BACKSTAGE_FIRST_THRESHOLD = 10;

    private const BACKSTAGE_SECOND_THRESHOLD = 5;

    /**
     * @param Item[] $items
     */
    public function __construct(
        private array $items
    ) {
    }

    public function updateQuality(): void
    {
        foreach ($this->items as $item) {
            match ($item->name) {
                self::AGED_BRIE => $this->updateAgedBrie($item),
                self::BACKSTAGE_PASSES => $this->updateBackstagePass($item),
                self::SULFURAS => $this->updateSulfuras($item),
                default => $this->updateNormalItem($item),
            };
        }
    }

    private function updateNormalItem(Item $item): void
    {
        $this->decreaseQuality($item);
        $this->decreaseSellIn($item);
        if ($this->isExpired($item)) {
            $this->decreaseQuality($item);
        }
    }

    private function updateAgedBrie(Item $item): void
    {
        $this->increaseQuality($item);
        $this->decreaseSellIn($item);
        if ($this->isExpired($item)) {
            $this->increaseQuality($item);
        }
    }

    private function updateBackstagePass(Item $item): void
    {
        $this->increaseQuality($item);
        if ($item->sellIn <= self::BACKSTAGE_FIRST_THRESHOLD) {
            $this->increaseQuality($item);
        }
        if ($item->sellIn <= self::BACKSTAGE_SECOND_THRESHOLD) {
            $this->increaseQuality($item);
        }
        $this->decreaseSellIn($item);
        if ($this->isExpired($item)) {
            $this->resetQuality($item);
        }
    }

    private function updateSulfuras(Item $item): void
    {
        // Objet légendaire : rien ne change jamais.
    }

    private function decreaseSellIn(Item $item): void
    {
        $item->sellIn = $item->sellIn - 1;
    }

    private function increaseQuality(Item $item): void
    {
        if ($item->quality < self::MAX_QUALITY) {
            $item->quality = $item->quality + 1;
        }
    }

    private function decreaseQuality(Item $item): void
    {
        if ($item->quality > self::MIN_QUALITY) {
            $item->quality = $item->quality - 1;
        }
    }

    private function resetQuality(Item $item): void
    {
        $item->quality = self::MIN_QUALITY;
    }

    private function isExpired(Item $item): bool
    {
        return $item->sellIn < 0;
    }
}
