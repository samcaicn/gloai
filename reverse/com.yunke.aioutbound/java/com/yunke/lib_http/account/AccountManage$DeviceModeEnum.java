package com.yunke.lib_http.account;
public final enum class AccountManage$DeviceModeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_http.account.AccountManage$DeviceModeEnum[] $VALUES;
    public static final enum com.yunke.lib_http.account.AccountManage$DeviceModeEnum BLUETOOTH;
    public static final enum com.yunke.lib_http.account.AccountManage$DeviceModeEnum OUTBOT_BT;
    public static final enum com.yunke.lib_http.account.AccountManage$DeviceModeEnum OUTBOT_EARPHONE;
    public static final enum com.yunke.lib_http.account.AccountManage$DeviceModeEnum PHONE_BRIDGE;
    public static final enum com.yunke.lib_http.account.AccountManage$DeviceModeEnum TUTU;
    private final int type;

    private static final synthetic com.yunke.lib_http.account.AccountManage$DeviceModeEnum[] $values()
    {
        return new com.yunke.lib_http.account.AccountManage$DeviceModeEnum[] {com.yunke.lib_http.account.AccountManage$DeviceModeEnum.PHONE_BRIDGE, com.yunke.lib_http.account.AccountManage$DeviceModeEnum.BLUETOOTH, com.yunke.lib_http.account.AccountManage$DeviceModeEnum.TUTU, com.yunke.lib_http.account.AccountManage$DeviceModeEnum.OUTBOT_BT, com.yunke.lib_http.account.AccountManage$DeviceModeEnum.OUTBOT_EARPHONE});
    }

    static AccountManage$DeviceModeEnum()
    {
        com.yunke.lib_http.account.AccountManage$DeviceModeEnum.PHONE_BRIDGE = new com.yunke.lib_http.account.AccountManage$DeviceModeEnum("PHONE_BRIDGE", 0, 0);
        com.yunke.lib_http.account.AccountManage$DeviceModeEnum.BLUETOOTH = new com.yunke.lib_http.account.AccountManage$DeviceModeEnum("BLUETOOTH", 1, 1);
        com.yunke.lib_http.account.AccountManage$DeviceModeEnum.TUTU = new com.yunke.lib_http.account.AccountManage$DeviceModeEnum("TUTU", 2, 2);
        com.yunke.lib_http.account.AccountManage$DeviceModeEnum.OUTBOT_BT = new com.yunke.lib_http.account.AccountManage$DeviceModeEnum("OUTBOT_BT", 3, 3);
        com.yunke.lib_http.account.AccountManage$DeviceModeEnum.OUTBOT_EARPHONE = new com.yunke.lib_http.account.AccountManage$DeviceModeEnum("OUTBOT_EARPHONE", 4, 4);
        kotlin.enums.EnumEntries v0_7 = com.yunke.lib_http.account.AccountManage$DeviceModeEnum.$values();
        com.yunke.lib_http.account.AccountManage$DeviceModeEnum.$VALUES = v0_7;
        com.yunke.lib_http.account.AccountManage$DeviceModeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_7);
        return;
    }

    private AccountManage$DeviceModeEnum(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_http.account.AccountManage$DeviceModeEnum.$ENTRIES;
    }

    public static com.yunke.lib_http.account.AccountManage$DeviceModeEnum valueOf(String p1)
    {
        return ((com.yunke.lib_http.account.AccountManage$DeviceModeEnum) Enum.valueOf(com.yunke.lib_http.account.AccountManage$DeviceModeEnum, p1));
    }

    public static com.yunke.lib_http.account.AccountManage$DeviceModeEnum[] values()
    {
        return ((com.yunke.lib_http.account.AccountManage$DeviceModeEnum[]) com.yunke.lib_http.account.AccountManage$DeviceModeEnum.$VALUES.clone());
    }

    public final int getType()
    {
        return this.type;
    }
}
