package com.gildedrose;

/**
 * Stratégie de vieillissement d'un article pour une journée.
 * Une implémentation par type d'article (principe de responsabilité unique).
 */
interface ItemUpdater {

    void update(Item item);
}
