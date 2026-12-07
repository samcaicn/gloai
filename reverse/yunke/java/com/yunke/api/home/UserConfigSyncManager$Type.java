package com.yunke.api.home;
final enum class UserConfigSyncManager$Type extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.home.UserConfigSyncManager$Type[] $VALUES;
    public static final enum com.yunke.api.home.UserConfigSyncManager$Type BOOL;
    public static final enum com.yunke.api.home.UserConfigSyncManager$Type INT;
    public static final enum com.yunke.api.home.UserConfigSyncManager$Type STRING;

    private static final synthetic com.yunke.api.home.UserConfigSyncManager$Type[] $values()
    {
        return new com.yunke.api.home.UserConfigSyncManager$Type[] {com.yunke.api.home.UserConfigSyncManager$Type.BOOL, com.yunke.api.home.UserConfigSyncManager$Type.INT, com.yunke.api.home.UserConfigSyncManager$Type.STRING});
    }

    static UserConfigSyncManager$Type()
    {
        com.yunke.api.home.UserConfigSyncManager$Type.BOOL = new com.yunke.api.home.UserConfigSyncManager$Type("BOOL", 0);
        com.yunke.api.home.UserConfigSyncManager$Type.INT = new com.yunke.api.home.UserConfigSyncManager$Type("INT", 1);
        com.yunke.api.home.UserConfigSyncManager$Type.STRING = new com.yunke.api.home.UserConfigSyncManager$Type("STRING", 2);
        kotlin.enums.a v0_3 = com.yunke.api.home.UserConfigSyncManager$Type.$values();
        com.yunke.api.home.UserConfigSyncManager$Type.$VALUES = v0_3;
        com.yunke.api.home.UserConfigSyncManager$Type.$ENTRIES = kotlin.enums.b.a(v0_3);
        return;
    }

    private UserConfigSyncManager$Type(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.home.UserConfigSyncManager$Type.$ENTRIES;
    }

    public static com.yunke.api.home.UserConfigSyncManager$Type valueOf(String p1)
    {
        return ((com.yunke.api.home.UserConfigSyncManager$Type) Enum.valueOf(com.yunke.api.home.UserConfigSyncManager$Type, p1));
    }

    public static com.yunke.api.home.UserConfigSyncManager$Type[] values()
    {
        return ((com.yunke.api.home.UserConfigSyncManager$Type[]) com.yunke.api.home.UserConfigSyncManager$Type.$VALUES.clone());
    }
}
