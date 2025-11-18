class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items){
            switch (item.name) {
                case "Aged Brie":{
                    item = updateAgedBrie(item);
                    break;
                }
                case "Sulfuras, Hand of Ragnaros":{
                    item = updateSulfuras(item);
                    break;
                }
                case "Backstage passes to a TAFKAL80ETC concert":{
                    item = updateBackstagePasses(item);
                    break;
                }
                case "Conjured Mana Cake":{
                    item = updateConjuredItem(item);
                    break;
                }
                default:{
                    item.sellIn -= 1;
                    if (item.quality > 0) {
                        item.quality -= 1;
                        if (item.sellIn < 0 && item.quality > 0) {
                            item.quality -= 1;
                        }
                    }
                    break;
                }                
            }
        }
        /*for (Item item : items) {
            if (!item.name.equals("Aged Brie") && !item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                if (item.quality > 0) {
                    if (!item.name.equals("Sulfuras, Hand of Ragnaros")) {
                        item.quality = item.quality - 1;
                    }
                }
            } else {
                if (item.quality < 50) {
                    item.quality = item.quality + 1;
                    if (item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                        if (item.sellIn < 11) {
                            if (item.quality < 50) {
                                item.quality = item.quality + 1;
                            }
                        }
                        if (item.sellIn < 6) {
                            if (item.quality < 50) {
                                item.quality = item.quality + 1;
                            }
                        }
                    }
                }
            }
            if (!item.name.equals("Sulfuras, Hand of Ragnaros")) {
                item.sellIn = item.sellIn - 1;
            }
            if (item.sellIn < 0) {
                if (!item.name.equals("Aged Brie")) {
                    if (!item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                        if (item.quality > 0) {
                            if (!item.name.equals("Sulfuras, Hand of Ragnaros")) {
                                item.quality = item.quality - 1;
                            }
                        }
                    } else {
                        item.quality = item.quality - item.quality;
                    }
                } else {
                    if (item.quality < 50) {
                        item.quality = item.quality + 1;
                    }
                }
            }
        }*/
    }

    private Item updateConjuredItem(Item item) {
        item.sellIn -= 1;
        if (item.quality > 0) {
            item.quality -= 2;
            if (item.sellIn < 0 && item.quality > 0) {
                item.quality -= 2;
            }
        }
        return item;
    }

    private Item updateBackstagePasses(Item item) {
        item.sellIn -= 1;
        if (item.quality < 50) {
            item.quality += 1;
            if (item.sellIn < 10 && item.quality < 50) {
                item.quality += 1;
            }
            if (item.sellIn < 5 && item.quality < 50) {
                item.quality += 1;
            }
        }
        if (item.sellIn < 0) {
            item.quality = 0;
        }
        return item;
    }

    private Item updateSulfuras(Item item) {
        return item;
    }

    private Item updateAgedBrie(Item item) {
        item.sellIn -= 1;
        if (item.quality < 50) {
            item.quality += 1;
            if (item.sellIn < 0 && item.quality < 50) {
                item.quality += 1;
            }
        }
        return item;
    }
}
