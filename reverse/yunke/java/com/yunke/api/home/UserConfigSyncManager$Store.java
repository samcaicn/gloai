package com.yunke.api.home;
final enum class UserConfigSyncManager$Store extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.home.UserConfigSyncManager$Store[] $VALUES;
    public static final enum com.yunke.api.home.UserConfigSyncManager$Store COMMON;
    public static final enum com.yunke.api.home.UserConfigSyncManager$Store USER;

    private static final synthetic com.yunke.api.home.UserConfigSyncManager$Store[] $values()
    {
        return new com.yunke.api.home.UserConfigSyncManager$Store[] {com.yunke.api.home.UserConfigSyncManager$Store.USER, com.yunke.api.home.UserConfigSyncManager$Store.COMMON});
    }

    static UserConfigSyncManager$Store()
    {
        com.yunke.api.home.UserConfigSyncManager$Store.USER = new com.yunke.api.home.UserConfigSyncManager$Store("USER", 0);
        com.yunke.api.home.UserConfigSyncManager$Store.COMMON = new com.yunke.api.home.UserConfigSyncManager$Store("COMMON", 1);
        kotlin.enums.a v0_1 = com.yunke.api.home.UserConfigSyncManager$Store.$values();
        com.yunke.api.home.UserConfigSyncManager$Store.$VALUES = v0_1;
        com.yunke.api.home.UserConfigSyncManager$Store.$ENTRIES = kotlin.enums.b.a(v0_1);
        return;
    }

    private UserConfigSyncManager$Store(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.home.UserConfigSyncManager$Store.$ENTRIES;
    }

    public static com.yunke.api.home.UserConfigSyncManager$Store valueOf(String p1)
    {
        return ((com.yunke.api.home.UserConfigSyncManager$Store) Enum.valueOf(com.yunke.api.home.UserConfigSyncManager$Store, p1));
    }

    public static com.yunke.api.home.UserConfigSyncManager$Store[] values()
    {
        return ((com.yunke.api.home.UserConfigSyncManager$Store[]) com.yunke.api.home.UserConfigSyncManager$Store.$VALUES.clone());
    }
}
