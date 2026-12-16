package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    private static final String AGED_BRIE = "Aged Brie";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE = "Backstage passes to a TAFKAL80ETC concert";
    private static final String CONJURED = "Conjured Mana Cake";

    /** Crée la boutique avec un seul article, fait passer une journée et renvoie l'article. */
    private Item unJourPassePour(String name, int sellIn, int quality) {
        Item[] items = new Item[] { new Item(name, sellIn, quality) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        return app.items[0];
    }

    // ---------------------------------------------------------------- Article normal

    @Test
    void article_normal_perd_1_de_qualite_et_1_de_sellIn_par_jour() {
        Item item = unJourPassePour("Un article normal", 10, 20);
        assertEquals(9, item.sellIn);
        assertEquals(19, item.quality);
    }

    @Test
    void article_normal_perd_2_de_qualite_le_jour_ou_sellIn_vaut_0() {
        Item item = unJourPassePour("Un article normal", 0, 20);
        assertEquals(-1, item.sellIn);
        assertEquals(18, item.quality);
    }

    @Test
    void article_normal_perime_perd_2_de_qualite_par_jour() {
        Item item = unJourPassePour("Un article normal", -5, 20);
        assertEquals(-6, item.sellIn);
        assertEquals(18, item.quality);
    }

    @Test
    void article_normal_qualite_ne_devient_jamais_negative() {
        Item item = unJourPassePour("Un article normal", 10, 0);
        assertEquals(0, item.quality);
    }

    @Test
    void article_normal_perime_avec_qualite_1_tombe_a_0_et_pas_en_dessous() {
        Item item = unJourPassePour("Un article normal", 0, 1);
        assertEquals(0, item.quality);
    }

    // ---------------------------------------------------------------- Aged Brie

    @Test
    void aged_brie_gagne_1_de_qualite_par_jour() {
        Item item = unJourPassePour(AGED_BRIE, 10, 20);
        assertEquals(9, item.sellIn);
        assertEquals(21, item.quality);
    }

    @Test
    void aged_brie_perime_gagne_2_de_qualite_par_jour() {
        Item item = unJourPassePour(AGED_BRIE, 0, 20);
        assertEquals(-1, item.sellIn);
        assertEquals(22, item.quality);
    }

    @Test
    void aged_brie_qualite_ne_depasse_jamais_50() {
        Item item = unJourPassePour(AGED_BRIE, 10, 50);
        assertEquals(50, item.quality);
    }

    @Test
    void aged_brie_perime_a_49_plafonne_a_50() {
        Item item = unJourPassePour(AGED_BRIE, 0, 49);
        assertEquals(50, item.quality);
    }

    // ---------------------------------------------------------------- Sulfuras

    @Test
    void sulfuras_ne_change_jamais() {
        Item item = unJourPassePour(SULFURAS, 0, 80);
        assertEquals(0, item.sellIn);
        assertEquals(80, item.quality);
    }

    @Test
    void sulfuras_perime_ne_change_jamais() {
        Item item = unJourPassePour(SULFURAS, -1, 80);
        assertEquals(-1, item.sellIn);
        assertEquals(80, item.quality);
    }

    // ---------------------------------------------------------------- Backstage passes

    @Test
    void backstage_a_plus_de_10_jours_gagne_1() {
        Item item = unJourPassePour(BACKSTAGE, 11, 20);
        assertEquals(10, item.sellIn);
        assertEquals(21, item.quality);
    }

    @Test
    void backstage_a_10_jours_gagne_2() {
        Item item = unJourPassePour(BACKSTAGE, 10, 20);
        assertEquals(22, item.quality);
    }

    @Test
    void backstage_a_6_jours_gagne_2() {
        Item item = unJourPassePour(BACKSTAGE, 6, 20);
        assertEquals(22, item.quality);
    }

    @Test
    void backstage_a_5_jours_gagne_3() {
        Item item = unJourPassePour(BACKSTAGE, 5, 20);
        assertEquals(23, item.quality);
    }

    @Test
    void backstage_a_1_jour_gagne_3() {
        Item item = unJourPassePour(BACKSTAGE, 1, 20);
        assertEquals(0, item.sellIn);
        assertEquals(23, item.quality);
    }

    @Test
    void backstage_apres_le_concert_tombe_a_0() {
        Item item = unJourPassePour(BACKSTAGE, 0, 20);
        assertEquals(-1, item.sellIn);
        assertEquals(0, item.quality);
    }

    @Test
    void backstage_a_5_jours_et_49_plafonne_a_50() {
        Item item = unJourPassePour(BACKSTAGE, 5, 49);
        assertEquals(50, item.quality);
    }

    @Test
    void backstage_a_10_jours_et_49_plafonne_a_50() {
        Item item = unJourPassePour(BACKSTAGE, 10, 49);
        assertEquals(50, item.quality);
    }

    // ---------------------------------------------------------------- Conjured (nouvelle fonctionnalité)

    @Test
    void conjured_perd_2_de_qualite_par_jour() {
        Item item = unJourPassePour(CONJURED, 10, 20);
        assertEquals(9, item.sellIn);
        assertEquals(18, item.quality);
    }

    @Test
    void conjured_perime_perd_4_de_qualite_par_jour() {
        Item item = unJourPassePour(CONJURED, 0, 20);
        assertEquals(-1, item.sellIn);
        assertEquals(16, item.quality);
    }

    @Test
    void conjured_qualite_ne_devient_jamais_negative() {
        Item item = unJourPassePour(CONJURED, 10, 1);
        assertEquals(0, item.quality);
    }

    @Test
    void conjured_perime_avec_qualite_3_tombe_a_0() {
        Item item = unJourPassePour(CONJURED, 0, 3);
        assertEquals(0, item.quality);
    }

    // ---------------------------------------------------------------- Plusieurs articles

    @Test
    void tous_les_articles_sont_mis_a_jour() {
        Item[] items = new Item[] {
            new Item("Un article normal", 10, 20),
            new Item(AGED_BRIE, 10, 20),
        };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(19, app.items[0].quality);
        assertEquals(21, app.items[1].quality);
    }
}
