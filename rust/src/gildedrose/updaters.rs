//! Une stratégie de mise à jour par catégorie d'objet (pattern Strategy).
//!
//! Pour ajouter une catégorie : créer une struct qui implémente `ItemUpdater`,
//! puis l'enregistrer dans `updater_for`. Le code existant ne change pas (Ouvert/Fermé).

use super::Item;

const AGED_BRIE: &str = "Aged Brie";
const BACKSTAGE_PASSES: &str = "Backstage passes to a TAFKAL80ETC concert";
const SULFURAS: &str = "Sulfuras, Hand of Ragnaros";
const CONJURED_PREFIX: &str = "Conjured";

const MIN_QUALITY: i32 = 0;
const MAX_QUALITY: i32 = 50;

/// Comportement de fin de journée d'une catégorie d'objet.
pub trait ItemUpdater {
    /// Fait passer une journée : la qualité d'abord, avec le `sell_in` du jour, puis le vieillissement.
    fn end_of_day(&self, item: &mut Item) {
        self.update_quality(item);
        item.sell_in -= 1;
    }

    /// Règle d'évolution de la qualité propre à la catégorie.
    fn update_quality(&self, item: &mut Item);
}

/// Fabrique : choisit la stratégie à partir du nom (on n'a pas le droit de modifier `Item`).
pub fn updater_for(name: &str) -> &'static dyn ItemUpdater {
    match name {
        SULFURAS => &Legendary,
        AGED_BRIE => &AgedBrie,
        BACKSTAGE_PASSES => &BackstagePass,
        _ if name.starts_with(CONJURED_PREFIX) => &Conjured,
        _ => &Normal,
    }
}

/// Objet ordinaire : -1 par jour, -2 une fois la date de vente dépassée.
struct Normal;

impl ItemUpdater for Normal {
    fn update_quality(&self, item: &mut Item) {
        decrease_quality(item, if is_past_sell_date(item) { 2 } else { 1 });
    }
}

/// Objet invoqué (« Conjured… ») : se dégrade deux fois plus vite qu'un objet ordinaire.
struct Conjured;

impl ItemUpdater for Conjured {
    fn update_quality(&self, item: &mut Item) {
        decrease_quality(item, if is_past_sell_date(item) { 4 } else { 2 });
    }
}

/// « Aged Brie » : se bonifie, +1 par jour, +2 une fois la date dépassée (comportement legacy).
struct AgedBrie;

impl ItemUpdater for AgedBrie {
    fn update_quality(&self, item: &mut Item) {
        increase_quality(item, if is_past_sell_date(item) { 2 } else { 1 });
    }
}

/// « Backstage passes » : +1, +2 à 10 jours ou moins, +3 à 5 jours ou moins, 0 après le concert.
struct BackstagePass;

impl ItemUpdater for BackstagePass {
    fn update_quality(&self, item: &mut Item) {
        if is_past_sell_date(item) {
            item.quality = MIN_QUALITY;
        } else if item.sell_in <= 5 {
            increase_quality(item, 3);
        } else if item.sell_in <= 10 {
            increase_quality(item, 2);
        } else {
            increase_quality(item, 1);
        }
    }
}

/// Objet légendaire (« Sulfuras ») : ne vieillit pas et ne perd jamais en qualité.
struct Legendary;

impl ItemUpdater for Legendary {
    fn end_of_day(&self, _item: &mut Item) {}

    fn update_quality(&self, _item: &mut Item) {}
}

/// Vrai si, à la fin de cette journée, la date de vente sera dépassée.
/// (Évalué avant le vieillissement, avec le `sell_in` du jour.)
fn is_past_sell_date(item: &Item) -> bool {
    item.sell_in <= 0
}

/// Augmente la qualité sans dépasser `MAX_QUALITY`.
/// Comme le code d'origine, laisse intacte une qualité déjà >= `MAX_QUALITY`.
fn increase_quality(item: &mut Item, amount: i32) {
    if item.quality < MAX_QUALITY {
        item.quality = (item.quality + amount).min(MAX_QUALITY);
    }
}

/// Diminue la qualité sans passer sous `MIN_QUALITY`.
/// Comme le code d'origine, laisse intacte une qualité déjà <= `MIN_QUALITY`.
fn decrease_quality(item: &mut Item, amount: i32) {
    if item.quality > MIN_QUALITY {
        item.quality = (item.quality - amount).max(MIN_QUALITY);
    }
}
