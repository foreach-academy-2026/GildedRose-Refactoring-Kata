//! Golden master : capture le comportement complet du code d'origine.
//!
//! Le fichier approuvé a été généré à partir du code legacy, avant tout refactoring.
//! Ne jamais l'éditer à la main. Pour ré-approuver (après un changement de
//! comportement *voulu*), supprimer le fichier, relancer `cargo test`, puis relire le diff git.

use rust::gildedrose::{GildedRose, Item};
use std::fs;
use std::path::Path;

const APPROVED: &str = concat!(
    env!("CARGO_MANIFEST_DIR"),
    "/tests/approved/golden_master.approved.txt"
);
const DAYS: usize = 12;

const NAMES: [&str; 7] = [
    "+5 Dexterity Vest",
    "Aged Brie",
    "Backstage passes to a TAFKAL80ETC concert",
    "Sulfuras, Hand of Ragnaros",
    "Sulfuras",
    "Conjured Mana Cake",
    "Elixir of the Mongoose",
];
const SELL_INS: [i32; 8] = [-1, 0, 1, 5, 6, 10, 11, 12];
const QUALITIES: [i32; 9] = [-1, 0, 1, 2, 48, 49, 50, 51, 80];

fn all_combinations() -> Vec<Item> {
    let mut items = Vec::new();
    for name in NAMES {
        for sell_in in SELL_INS {
            for quality in QUALITIES {
                items.push(Item::new(name, sell_in, quality));
            }
        }
    }
    items
}

fn simulate() -> String {
    let mut rose = GildedRose::new(all_combinations());
    let mut out = String::new();
    for day in 0..=DAYS {
        out.push_str(&format!("-------- day {} --------\n", day));
        for item in &rose.items {
            out.push_str(&format!("{}\n", item));
        }
        rose.update_quality();
    }
    out
}

#[test]
fn behaviour_matches_golden_master() {
    let actual = simulate();

    let expected = match fs::read_to_string(APPROVED) {
        Ok(content) => content,
        Err(_) => {
            fs::create_dir_all(Path::new(APPROVED).parent().unwrap()).unwrap();
            fs::write(APPROVED, &actual).unwrap();
            panic!(
                "Fichier approuvé créé : {}. Relire puis relancer les tests.",
                APPROVED
            );
        }
    };

    for (line_no, (a, e)) in actual.lines().zip(expected.lines()).enumerate() {
        assert_eq!(a, e, "Première différence à la ligne {}", line_no + 1);
    }
    assert_eq!(
        actual.lines().count(),
        expected.lines().count(),
        "Nombre de lignes différent"
    );
}
