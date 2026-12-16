class Item {
  constructor(name, sellIn, quality){
    this.name = name;
    this.sellIn = sellIn;
    this.quality = quality;
  }
}

// (+) Après modification : constantes pour éviter les valeurs "magiques" de la règle Conjured
const CONJURED = 'Conjured';
const MIN_QUALITY = 0;

// (+) Après modification : constantes pour les noms d'objets et le plafond, au lieu de textes et nombres "magiques"
const AGED_BRIE = 'Aged Brie';
const BACKSTAGE = 'Backstage passes to a TAFKAL80ETC concert';
const SULFURAS = 'Sulfuras, Hand of Ragnaros';
const MAX_QUALITY = 50;

// (+) Après modification : petites fonctions qui gardent la qualité entre 0 et 50
function increaseQuality(item) {
  if (item.quality < MAX_QUALITY) {
    item.quality = item.quality + 1;
  }
}

function decreaseQuality(item) {
  if (item.quality > MIN_QUALITY) {
    item.quality = item.quality - 1;
  }
}

// (+) Après modification : objet normal, perd 1 par jour, 2 une fois périmé
function updateNormalItem(item) {
  decreaseQuality(item);
  item.sellIn = item.sellIn - 1;
  if (item.sellIn < 0) {
    decreaseQuality(item);
  }
}

// (+) Après modification : Aged Brie gagne 1 par jour, 2 une fois périmé
function updateAgedBrie(item) {
  increaseQuality(item);
  item.sellIn = item.sellIn - 1;
  if (item.sellIn < 0) {
    increaseQuality(item);
  }
}

// (+) Après modification : Backstage gagne +1, +2 (10 jours ou moins), +3 (5 jours ou moins), puis 0 après le concert
function updateBackstage(item) {
  increaseQuality(item);
  if (item.sellIn < 11) {
    increaseQuality(item);
  }
  if (item.sellIn < 6) {
    increaseQuality(item);
  }
  item.sellIn = item.sellIn - 1;
  if (item.sellIn < 0) {
    item.quality = MIN_QUALITY;
  }
}

// (+) Après modification : Sulfuras est légendaire, rien ne change
function updateSulfuras(item) {
  // volontairement vide
}

// (+) Après modification : une petite fonction dédiée à Conjured (perd 2 par jour, 4 une fois périmé)
function updateConjured(item) {
  item.sellIn = item.sellIn - 1;
  const loss = item.sellIn < 0 ? 4 : 2;
  item.quality = Math.max(MIN_QUALITY, item.quality - loss);
}

class Shop {
  constructor(items=[]){
    this.items = items;
  }
  updateQuality() {
    /*
    (-) Avant modification
    for (let i = 0; i < this.items.length; i++) {
      // (+) Après modification : un objet Conjured est traité à part, puis on passe à l'objet suivant
      if (this.items[i].name.startsWith(CONJURED)) {
        updateConjured(this.items[i]);
        continue;
      }

      if (this.items[i].name != 'Aged Brie' && this.items[i].name != 'Backstage passes to a TAFKAL80ETC concert') {
        if (this.items[i].quality > 0) {
          if (this.items[i].name != 'Sulfuras, Hand of Ragnaros') {
            this.items[i].quality = this.items[i].quality - 1;
          }
        }
      } else {
        if (this.items[i].quality < 50) {
          this.items[i].quality = this.items[i].quality + 1;
          if (this.items[i].name == 'Backstage passes to a TAFKAL80ETC concert') {
            if (this.items[i].sellIn < 11) {
              if (this.items[i].quality < 50) {
                this.items[i].quality = this.items[i].quality + 1;
              }
            }
            if (this.items[i].sellIn < 6) {
              if (this.items[i].quality < 50) {
                this.items[i].quality = this.items[i].quality + 1;
              }
            }
          }
        }
      }
      if (this.items[i].name != 'Sulfuras, Hand of Ragnaros') {
        this.items[i].sellIn = this.items[i].sellIn - 1;
      }
      if (this.items[i].sellIn < 0) {
        if (this.items[i].name != 'Aged Brie') {
          if (this.items[i].name != 'Backstage passes to a TAFKAL80ETC concert') {
            if (this.items[i].quality > 0) {
              if (this.items[i].name != 'Sulfuras, Hand of Ragnaros') {
                this.items[i].quality = this.items[i].quality - 1;
              }
            }
          } else {
            this.items[i].quality = this.items[i].quality - this.items[i].quality;
          }
        } else {
          if (this.items[i].quality < 50) {
            this.items[i].quality = this.items[i].quality + 1;
          }
        }
      }
    }
    */

    // (+) Après modification : pour chaque objet, le switch choisit la fonction qui correspond à son type
    for (const item of this.items) {
      const type = item.name.startsWith(CONJURED) ? CONJURED : item.name;
      switch (type) {
        case AGED_BRIE:
          updateAgedBrie(item);
          break;
        case BACKSTAGE:
          updateBackstage(item);
          break;
        case SULFURAS:
          updateSulfuras(item);
          break;
        case CONJURED:
          updateConjured(item);
          break;
        default:
          updateNormalItem(item);
      }
    }

    return this.items;
  }
}

module.exports = {
  Item,
  Shop
}
