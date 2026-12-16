const { Shop, Item } = require("../src/gilded_rose");

describe("Gilded Rose", function () {
  it("un objet normal perd 1 de qualité et 1 jour par jour", function () {
    // Arrange : une boutique avec un objet normal
    const gildedRose = new Shop([new Item("+5 Dexterity Vest", 10, 20)]);

    // Act : on passe une journée
    const items = gildedRose.updateQuality();

    // Assert : on vérifie le résultat
    expect(items[0].sellIn).toBe(9);
    expect(items[0].quality).toBe(19);
  });

    it("un objet normal périmé perd 2 de qualité", function () {
    // Arrange :
    const gildedRose = new Shop([new Item("foo", 0, 10)]);

    // Act : 
    const items = gildedRose.updateQuality();

    // Assert :
    expect(items[0].quality).toBe(8);
  });

  it("Aged Brie gagne en qualité", function () {
    // Arrange :
    const gildedRose = new Shop([new Item("Aged Brie", 5, 10)]);

    // Act : 
    const items = gildedRose.updateQuality();

    // Assert :
    expect(items[0].quality).toBe(11);
  });

  it("Sulfuras ne change jamais", function () {
    // Arrange :
    const gildedRose = new Shop([new Item("Sulfuras, Hand of Ragnaros", 5, 80)]);

    // Act :
    const items = gildedRose.updateQuality();

    // Assert :
    expect(items[0].quality).toBe(80);
    expect(items[0].sellIn).toBe(5);
  });

  it("billet de concert : +1 à plus de 10 jours", function () {
    // Arrange :
    const gildedRose = new Shop([new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20)]);

    // Act :
    const items = gildedRose.updateQuality();

    // Assert :
    expect(items[0].quality).toBe(21);
  });

  it("billet de concert : +2 à 10 jours ou moins", function () {
    // Arrange :
    const gildedRose = new Shop([new Item("Backstage passes to a TAFKAL80ETC concert", 10, 20)]);

    // Act :
    const items = gildedRose.updateQuality();

    // Assert :
    expect(items[0].quality).toBe(22);
  });

  it("billet de concert : +3 à 5 jours ou moins", function () {
    // Arrange :
    const gildedRose = new Shop([new Item("Backstage passes to a TAFKAL80ETC concert", 5, 20)]);

    // Act :
    const items = gildedRose.updateQuality();

    // Assert :
    expect(items[0].quality).toBe(23);
  });

  it("billet de concert : qualité à 0 après le concert", function () {
    // Arrange :
    const gildedRose = new Shop([new Item("Backstage passes to a TAFKAL80ETC concert", 0, 20)]);

    // Act :
    const items = gildedRose.updateQuality();

    // Assert :
    expect(items[0].quality).toBe(0);
  });

  it("la qualité n'est jamais négative", function () {
    // Arrange :
    const gildedRose = new Shop([new Item("foo", 5, 0)]);

    // Act :
    const items = gildedRose.updateQuality();

    // Assert :
    expect(items[0].quality).toBe(0);
  });

  it("la qualité ne dépasse jamais 50", function () {
    // Arrange :
   const gildedRose = new Shop([new Item("Aged Brie", 5, 50)]);

    // Act :
    const items = gildedRose.updateQuality();

    // Assert :
    expect(items[0].quality).toBe(50);
  });

  it("Conjured perd 2 de qualité par jour", function () {
    // Arrange : un objet Conjured pas encore périmé
    const gildedRose = new Shop([new Item("Conjured Mana Cake", 3, 6)]);

    // Act : on passe une journée
    const items = gildedRose.updateQuality();

    // Assert : 1 jour de moins et 2 de qualité en moins
    expect(items[0].sellIn).toBe(2);
    expect(items[0].quality).toBe(4);
  });

  it("Conjured périmé perd 4 de qualité par jour", function () {
    // Arrange : un objet Conjured dont la date est passée
    const gildedRose = new Shop([new Item("Conjured Mana Cake", 0, 10)]);

    // Act : on passe une journée
    const items = gildedRose.updateQuality();

    // Assert : la qualité baisse 2 fois plus vite, donc de 4
    expect(items[0].quality).toBe(6);
  });

});