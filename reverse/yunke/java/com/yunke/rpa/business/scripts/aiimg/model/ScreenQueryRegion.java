package com.yunke.rpa.business.scripts.aiimg.model;
public final enum class ScreenQueryRegion extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion[] $VALUES;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion BOTTOM_HALF;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion BOTTOM_LEFT_QUARTER;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion BOTTOM_RIGHT_QUARTER;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion CENTER;
    public static final com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion$Companion Companion;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion FULL_SCREEN;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion LEFT_HALF;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion RIGHT_HALF;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion TOP_HALF;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion TOP_LEFT_QUARTER;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion TOP_RIGHT_QUARTER;
    private final String description;
    private final String promptText;
    private final String regionName;

    private static final synthetic com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion[] $values()
    {
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v2 = com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.BOTTOM_HALF;
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v4 = com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.RIGHT_HALF;
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v6 = com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.TOP_RIGHT_QUARTER;
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v8 = com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.BOTTOM_RIGHT_QUARTER;
        return new com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion[] {com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.FULL_SCREEN, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.CENTER});
    }

    static ScreenQueryRegion()
    {
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.FULL_SCREEN = new com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion("FULL_SCREEN", 0, "full_screen", "整个屏幕", "查询");
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.TOP_HALF = new com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion("TOP_HALF", 1, "top_half", "屏幕上半部分", "仅在上半部分查询");
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.BOTTOM_HALF = new com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion("BOTTOM_HALF", 2, "bottom_half", "屏幕下半部分", "仅在下半部分查询");
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.LEFT_HALF = new com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion("LEFT_HALF", 3, "left_half", "屏幕左半部分", "仅左半部分查询");
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.RIGHT_HALF = new com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion("RIGHT_HALF", 4, "right_half", "屏幕右半部分", "仅在右半部分查询");
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.TOP_LEFT_QUARTER = new com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion("TOP_LEFT_QUARTER", 5, "top_left_quarter", "屏幕左上角1/4区域", "仅在左上角1/4区域查询");
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.TOP_RIGHT_QUARTER = new com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion("TOP_RIGHT_QUARTER", 6, "top_right_quarter", "屏幕右上角1/4区域", "仅在右上角1/4区域查询");
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.BOTTOM_LEFT_QUARTER = new com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion("BOTTOM_LEFT_QUARTER", 7, "bottom_left_quarter", "屏幕左下角1/4区域", "仅在左下角1/4区域查询");
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.BOTTOM_RIGHT_QUARTER = new com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion("BOTTOM_RIGHT_QUARTER", 8, "bottom_right_quarter", "屏幕右下角1/4区域", "仅在右下角1/4区域查询");
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.CENTER = new com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion("CENTER", 9, "center", "屏幕中心区域", "仅在中心区域查询");
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion$Companion v0_4 = com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.$values();
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.$VALUES = v0_4;
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.$ENTRIES = kotlin.enums.b.a(v0_4);
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.Companion = new com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion$Companion(0);
        return;
    }

    private ScreenQueryRegion(String p1, int p2, String p3, String p4, String p5)
    {
        super(p1, p2);
        super.regionName = p3;
        super.description = p4;
        super.promptText = p5;
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.$ENTRIES;
    }

    public static com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion valueOf(String p1)
    {
        return ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) Enum.valueOf(com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion, p1));
    }

    public static com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion[] values()
    {
        return ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion[]) com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.$VALUES.clone());
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final String getPromptText()
    {
        return this.promptText;
    }

    public final String getRegionName()
    {
        return this.regionName;
    }
}
