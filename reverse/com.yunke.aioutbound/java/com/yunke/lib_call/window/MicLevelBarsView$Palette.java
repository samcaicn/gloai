package com.yunke.lib_call.window;
final enum class MicLevelBarsView$Palette extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_call.window.MicLevelBarsView$Palette[] $VALUES;
    public static final enum com.yunke.lib_call.window.MicLevelBarsView$Palette BOOSTED;
    public static final enum com.yunke.lib_call.window.MicLevelBarsView$Palette NORMAL;
    public static final enum com.yunke.lib_call.window.MicLevelBarsView$Palette REDUCED;

    private static final synthetic com.yunke.lib_call.window.MicLevelBarsView$Palette[] $values()
    {
        return new com.yunke.lib_call.window.MicLevelBarsView$Palette[] {com.yunke.lib_call.window.MicLevelBarsView$Palette.NORMAL, com.yunke.lib_call.window.MicLevelBarsView$Palette.BOOSTED, com.yunke.lib_call.window.MicLevelBarsView$Palette.REDUCED});
    }

    static MicLevelBarsView$Palette()
    {
        com.yunke.lib_call.window.MicLevelBarsView$Palette.NORMAL = new com.yunke.lib_call.window.MicLevelBarsView$Palette("NORMAL", 0);
        com.yunke.lib_call.window.MicLevelBarsView$Palette.BOOSTED = new com.yunke.lib_call.window.MicLevelBarsView$Palette("BOOSTED", 1);
        com.yunke.lib_call.window.MicLevelBarsView$Palette.REDUCED = new com.yunke.lib_call.window.MicLevelBarsView$Palette("REDUCED", 2);
        kotlin.enums.EnumEntries v0_3 = com.yunke.lib_call.window.MicLevelBarsView$Palette.$values();
        com.yunke.lib_call.window.MicLevelBarsView$Palette.$VALUES = v0_3;
        com.yunke.lib_call.window.MicLevelBarsView$Palette.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_3);
        return;
    }

    private MicLevelBarsView$Palette(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_call.window.MicLevelBarsView$Palette.$ENTRIES;
    }

    public static com.yunke.lib_call.window.MicLevelBarsView$Palette valueOf(String p1)
    {
        return ((com.yunke.lib_call.window.MicLevelBarsView$Palette) Enum.valueOf(com.yunke.lib_call.window.MicLevelBarsView$Palette, p1));
    }

    public static com.yunke.lib_call.window.MicLevelBarsView$Palette[] values()
    {
        return ((com.yunke.lib_call.window.MicLevelBarsView$Palette[]) com.yunke.lib_call.window.MicLevelBarsView$Palette.$VALUES.clone());
    }
}
