package com.gildedrose;

class GildedRose {

    private static final int MAX_QUALITY = 50;
    private static final int MIN_QUALITY = 0;

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    private boolean isAgedBrie(Item item) {
        return item.name.equals("Aged Brie");
    }

    private boolean isBackstage(Item item) {
        return item.name.equals("Backstage passes to a TAFKAL80ETC concert");
    }

    private boolean isSulfuras(Item item) {
        return item.name.equals("Sulfuras, Hand of Ragnaros");
    }

    private boolean isConjured(Item item) {
        return item.name.startsWith("Conjured");
    }

    private void increaseQuality(Item item) {
        if (item.quality < MAX_QUALITY) {
            item.quality++;
        }
    }

    private void decreaseQuality(Item item) {
        if (item.quality > MIN_QUALITY) {
            item.quality--;
        }
    }

    public void updateQuality() {
        for (Item item : items) {
            if (!isAgedBrie(item) && !isBackstage(item)) {
                if (!isSulfuras(item)) {
                    decreaseQuality(item);
                    if (isConjured(item)) {
                        decreaseQuality(item);
                    }
                }
            } else {
                increaseQuality(item);
                if (isBackstage(item)) {
                    if (item.sellIn < 11) {
                        increaseQuality(item);
                    }
                    if (item.sellIn < 6) {
                        increaseQuality(item);
                    }
                }
            }

            if (!isSulfuras(item)) {
                item.sellIn = item.sellIn - 1;
            }

            if (item.sellIn < 0) {
                if (!isAgedBrie(item)) {
                    if (!isBackstage(item)) {
                        if (!isSulfuras(item)) {
                            decreaseQuality(item);
                            if (isConjured(item)) {
                                decreaseQuality(item);
                            }
                        }
                    } else {
                        item.quality = MIN_QUALITY;
                    }
                } else {
                    increaseQuality(item);
                }
            }
        }
    }
}
