package com.yunke.lib_common.util;
public final enum class NetworkQuality extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_common.util.NetworkQuality[] $VALUES;
    public static final enum com.yunke.lib_common.util.NetworkQuality EXCELLENT;
    public static final enum com.yunke.lib_common.util.NetworkQuality FAIR;
    public static final enum com.yunke.lib_common.util.NetworkQuality GOOD;
    public static final enum com.yunke.lib_common.util.NetworkQuality NO_NETWORK;
    public static final enum com.yunke.lib_common.util.NetworkQuality POOR;

    private static final synthetic com.yunke.lib_common.util.NetworkQuality[] $values()
    {
        return new com.yunke.lib_common.util.NetworkQuality[] {com.yunke.lib_common.util.NetworkQuality.EXCELLENT, com.yunke.lib_common.util.NetworkQuality.GOOD, com.yunke.lib_common.util.NetworkQuality.FAIR, com.yunke.lib_common.util.NetworkQuality.POOR, com.yunke.lib_common.util.NetworkQuality.NO_NETWORK});
    }

    static NetworkQuality()
    {
        com.yunke.lib_common.util.NetworkQuality.EXCELLENT = new com.yunke.lib_common.util.NetworkQuality("EXCELLENT", 0);
        com.yunke.lib_common.util.NetworkQuality.GOOD = new com.yunke.lib_common.util.NetworkQuality("GOOD", 1);
        com.yunke.lib_common.util.NetworkQuality.FAIR = new com.yunke.lib_common.util.NetworkQuality("FAIR", 2);
        com.yunke.lib_common.util.NetworkQuality.POOR = new com.yunke.lib_common.util.NetworkQuality("POOR", 3);
        com.yunke.lib_common.util.NetworkQuality.NO_NETWORK = new com.yunke.lib_common.util.NetworkQuality("NO_NETWORK", 4);
        kotlin.enums.EnumEntries v0_7 = com.yunke.lib_common.util.NetworkQuality.$values();
        com.yunke.lib_common.util.NetworkQuality.$VALUES = v0_7;
        com.yunke.lib_common.util.NetworkQuality.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_7);
        return;
    }

    private NetworkQuality(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_common.util.NetworkQuality.$ENTRIES;
    }

    public static com.yunke.lib_common.util.NetworkQuality valueOf(String p1)
    {
        return ((com.yunke.lib_common.util.NetworkQuality) Enum.valueOf(com.yunke.lib_common.util.NetworkQuality, p1));
    }

    public static com.yunke.lib_common.util.NetworkQuality[] values()
    {
        return ((com.yunke.lib_common.util.NetworkQuality[]) com.yunke.lib_common.util.NetworkQuality.$VALUES.clone());
    }
}
