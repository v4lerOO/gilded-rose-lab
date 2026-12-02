package com.gildedrose;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    // Refactor
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED = "Conjured Mana Cake";

    private static final int MAX_QUALITY = 50;

    private boolean positiveQuality(Item item) {
        return item.quality > 0;
    }
    
    private boolean bellowMaxQuality(Item item) {
        return item.quality < MAX_QUALITY;
    }

    private boolean negativeSellIn(Item item) {
        return item.sellIn < 0;
    }

    private int substractOneQuality(Item item) {
        return item.quality - 1;
    }

    private int addOneQuality(Item item) {
        return item.quality + 1;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            Item item = items[i];
            if (!/*items[i]*/item.name.equals(/*"Aged Brie"*/AGED_BRIE)
                    && !/*items[i]*/item.name.equals(/*"Backstage passes to a TAFKAL80ETC concert"*/BACKSTAGE_PASSES)) {
                if (/*items[i].quality > 0*/positiveQuality(/*items[i]*/item)) {
                    if (!/*items[i]*/item.name.equals("Sulfuras, Hand of Ragnaros")) {
                        /*items[i]*/item.quality = /*items[i]item.quality - 1*/substractOneQuality(/*items[i]*/item);
                    }
                }
            } else {
                if (/*items[i].quality < 50*/bellowMaxQuality(/*items[i]*/item)) {
                    /*items[i]*/item.quality = /*items[i]item.quality + 1*/addOneQuality(/*items[i]*/item);

                    if (/*items[i]*/item.name.equals(/*"Backstage passes to a TAFKAL80ETC concert"*/BACKSTAGE_PASSES)) {
                        if (/*items[i]*/item.sellIn < 11) {
                            if (/*items[i].quality < 50*/bellowMaxQuality(/*items[i]*/item)) {
                                /*items[i]*/item.quality = /*items[i]item.quality + 1*/addOneQuality(/*items[i]*/item);
                            }
                        }

                        if (/*items[i]*/item.sellIn < 6) {
                            if (/*items[i].quality < 50*/bellowMaxQuality(/*items[i]*/item)) {
                                /*items[i]*/item.quality = /*items[i]item.quality + 1*/addOneQuality(/*items[i]*/item);
                            }
                        }
                    }
                }
            }

            if (!/*items[i]*/item.name.equals(/*"Sulfuras, Hand of Ragnaros"*/SULFURAS)) {
                /*items[i]*/item.sellIn = /*items[i]*/item.sellIn - 1;
            }

            if (/*items[i].sellIn < 0*/negativeSellIn(/*items[i]*/item)) {
                if (!/*items[i]*/item.name.equals(/*"Aged Brie"*/AGED_BRIE)) {
                    if (!/*items[i]*/item.name.equals(/*"Backstage passes to a TAFKAL80ETC concert"*/BACKSTAGE_PASSES)) {
                        if (/*items[i].quality > 0*/positiveQuality(/*items[i]*/item)) {
                            if (!/*items[i]*/item.name.equals(/*"Sulfuras, Hand of Ragnaros"*/SULFURAS)) {
                                /*items[i]*/item.quality = /*items[i]item.quality - 1*/substractOneQuality(/*items[i]*/item);
                            }
                        }
                    } else {
                        /*items[i]*/item.quality = /*items[i]*/item.quality - /*items[i]*/item.quality;
                    }
                } else {
                    if (/*items[i].quality < 50*/bellowMaxQuality(/*items[i]*/item)) {
                        /*items[i]*/item.quality = /*items[i]item.quality + 1*/addOneQuality(/*items[i]*/item);
                    }
                }
            }
            
            if (item.name.equals(CONJURED)) {
                //item.sellIn = item.sellIn - 1;
                if (item.sellIn > 0) {
                    item.quality = substractOneQuality(item);
                } else {
                    item.quality = item.quality - 2;
                }

                if (item.quality < 0) {
                    item.quality = 0;
                }
            }
        }
    }
}
