//! Règles métier de la Gilded Rose : un test par règle.
//! Ces tests documentent le comportement ; le golden master attrape tout le reste.

use rust::gildedrose::{GildedRose, Item};

const BRIE: &str = "Aged Brie";
const BACKSTAGE: &str = "Backstage passes to a TAFKAL80ETC concert";
const SULFURAS: &str = "Sulfuras, Hand of Ragnaros";
const NORMAL: &str = "+5 Dexterity Vest";

/// Fait passer une journée sur un seul objet et renvoie (sell_in, quality).
fn after_one_day(name: &str, sell_in: i32, quality: i32) -> (i32, i32) {
    let mut rose = GildedRose::new(vec![Item::new(name, sell_in, quality)]);
    rose.update_quality();
    let item = &rose.items[0];
    assert_eq!(item.name, name, "le nom ne doit jamais changer");
    (item.sell_in, item.quality)
}

// --- Objets normaux -------------------------------------------------------

#[test]
fn normal_item_loses_one_quality_and_one_day() {
    assert_eq!(after_one_day(NORMAL, 10, 20), (9, 19));
}

#[test]
fn normal_item_degrades_twice_as_fast_once_expired() {
    assert_eq!(after_one_day(NORMAL, 0, 20), (-1, 18));
    assert_eq!(after_one_day(NORMAL, -5, 20), (-6, 18));
}

#[test]
fn quality_is_never_negative() {
    assert_eq!(after_one_day(NORMAL, 5, 0), (4, 0));
    assert_eq!(after_one_day(NORMAL, 0, 1), (-1, 0));
}

// --- Aged Brie ------------------------------------------------------------

#[test]
fn aged_brie_increases_in_quality() {
    assert_eq!(after_one_day(BRIE, 2, 0), (1, 1));
}

#[test]
fn aged_brie_increases_twice_as_fast_once_expired() {
    // comportement legacy : la spec ne le dit pas, mais le code le fait.
    assert_eq!(after_one_day(BRIE, 0, 10), (-1, 12));
}

#[test]
fn quality_never_exceeds_fifty() {
    assert_eq!(after_one_day(BRIE, 5, 50), (4, 50));
    assert_eq!(after_one_day(BRIE, 0, 49), (-1, 50));
}

// --- Sulfuras -------------------------------------------------------------

#[test]
fn sulfuras_never_changes() {
    assert_eq!(after_one_day(SULFURAS, 0, 80), (0, 80));
    assert_eq!(after_one_day(SULFURAS, -1, 80), (-1, 80));
    assert_eq!(after_one_day(SULFURAS, 10, 80), (10, 80));
}

// --- Backstage passes -----------------------------------------------------

#[test]
fn backstage_increases_by_one_when_more_than_ten_days() {
    assert_eq!(after_one_day(BACKSTAGE, 11, 20), (10, 21));
}

#[test]
fn backstage_increases_by_two_when_ten_days_or_less() {
    assert_eq!(after_one_day(BACKSTAGE, 10, 20), (9, 22));
    assert_eq!(after_one_day(BACKSTAGE, 6, 20), (5, 22));
}

#[test]
fn backstage_increases_by_three_when_five_days_or_less() {
    assert_eq!(after_one_day(BACKSTAGE, 5, 20), (4, 23));
    assert_eq!(after_one_day(BACKSTAGE, 1, 20), (0, 23));
}

#[test]
fn backstage_quality_is_capped_at_fifty() {
    assert_eq!(after_one_day(BACKSTAGE, 5, 49), (4, 50));
    assert_eq!(after_one_day(BACKSTAGE, 10, 49), (9, 50));
}

#[test]
fn backstage_quality_drops_to_zero_after_concert() {
    assert_eq!(after_one_day(BACKSTAGE, 0, 20), (-1, 0));
}

// --- Conjured (nouvelle fonctionnalité) -----------------------------------
// Interprétation : « se dégrade deux fois plus vite qu'un objet normal »,
// donc -2 par jour, -4 une fois la date dépassée, jamais sous 0.

const CONJURED: &str = "Conjured Mana Cake";

#[test]
fn conjured_item_degrades_twice_as_fast_as_normal() {
    assert_eq!(after_one_day(CONJURED, 3, 6), (2, 4));
}

#[test]
fn conjured_item_degrades_four_per_day_once_expired() {
    assert_eq!(after_one_day(CONJURED, 0, 10), (-1, 6));
}

#[test]
fn conjured_item_quality_is_never_negative() {
    assert_eq!(after_one_day(CONJURED, 3, 1), (2, 0));
    assert_eq!(after_one_day(CONJURED, 0, 3), (-1, 0));
}

#[test]
fn any_item_whose_name_starts_with_conjured_is_conjured() {
    assert_eq!(after_one_day("Conjured Elixir", 5, 10), (4, 8));
}

// --- Valeurs hors bornes : comportement legacy à préserver ---------------

#[test]
fn out_of_range_qualities_are_left_as_is() {
    // comportement legacy : pas de « clamp » des valeurs d'entrée invalides.
    assert_eq!(after_one_day(NORMAL, 5, -1), (4, -1));
    assert_eq!(after_one_day(BRIE, 5, 51), (4, 51));
    assert_eq!(after_one_day(NORMAL, 5, 51), (4, 50));
}

#[test]
fn several_items_are_updated_independently() {
    let mut rose = GildedRose::new(vec![Item::new(NORMAL, 10, 20), Item::new(BRIE, 2, 0)]);
    rose.update_quality();
    assert_eq!((rose.items[0].sell_in, rose.items[0].quality), (9, 19));
    assert_eq!((rose.items[1].sell_in, rose.items[1].quality), (1, 1));
}
