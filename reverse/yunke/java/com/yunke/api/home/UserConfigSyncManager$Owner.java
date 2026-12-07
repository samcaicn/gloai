package com.yunke.api.home;
final enum class UserConfigSyncManager$Owner extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.home.UserConfigSyncManager$Owner[] $VALUES;
    public static final enum com.yunke.api.home.UserConfigSyncManager$Owner LIVE;
    public static final enum com.yunke.api.home.UserConfigSyncManager$Owner MAIN;

    private static final synthetic com.yunke.api.home.UserConfigSyncManager$Owner[] $values()
    {
        return new com.yunke.api.home.UserConfigSyncManager$Owner[] {com.yunke.api.home.UserConfigSyncManager$Owner.MAIN, com.yunke.api.home.UserConfigSyncManager$Owner.LIVE});
    }

    static UserConfigSyncManager$Owner()
    {
        com.yunke.api.home.UserConfigSyncManager$Owner.MAIN = new com.yunke.api.home.UserConfigSyncManager$Owner("MAIN", 0);
        com.yunke.api.home.UserConfigSyncManager$Owner.LIVE = new com.yunke.api.home.UserConfigSyncManager$Owner("LIVE", 1);
        kotlin.enums.a v0_1 = com.yunke.api.home.UserConfigSyncManager$Owner.$values();
        com.yunke.api.home.UserConfigSyncManager$Owner.$VALUES = v0_1;
        com.yunke.api.home.UserConfigSyncManager$Owner.$ENTRIES = kotlin.enums.b.a(v0_1);
        return;
    }

    private UserConfigSyncManager$Owner(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.home.UserConfigSyncManager$Owner.$ENTRIES;
    }

    public static com.yunke.api.home.UserConfigSyncManager$Owner valueOf(String p1)
    {
        return ((com.yunke.api.home.UserConfigSyncManager$Owner) Enum.valueOf(com.yunke.api.home.UserConfigSyncManager$Owner, p1));
    }

    public static com.yunke.api.home.UserConfigSyncManager$Owner[] values()
    {
        return ((com.yunke.api.home.UserConfigSyncManager$Owner[]) com.yunke.api.home.UserConfigSyncManager$Owner.$VALUES.clone());
    }
}
