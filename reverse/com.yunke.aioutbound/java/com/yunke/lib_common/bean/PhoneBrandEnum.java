package com.yunke.lib_common.bean;
public final enum class PhoneBrandEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_common.bean.PhoneBrandEnum[] $VALUES;
    public static final enum com.yunke.lib_common.bean.PhoneBrandEnum HONOR;
    public static final enum com.yunke.lib_common.bean.PhoneBrandEnum HUAWEI;
    public static final enum com.yunke.lib_common.bean.PhoneBrandEnum LENOVO;
    public static final enum com.yunke.lib_common.bean.PhoneBrandEnum MEIZU;
    public static final enum com.yunke.lib_common.bean.PhoneBrandEnum MOTOROLA;
    public static final enum com.yunke.lib_common.bean.PhoneBrandEnum OPPO;
    public static final enum com.yunke.lib_common.bean.PhoneBrandEnum REALME;
    public static final enum com.yunke.lib_common.bean.PhoneBrandEnum VIVO;
    public static final enum com.yunke.lib_common.bean.PhoneBrandEnum XIAOMI;

    private static final synthetic com.yunke.lib_common.bean.PhoneBrandEnum[] $values()
    {
        com.yunke.lib_common.bean.PhoneBrandEnum v2 = com.yunke.lib_common.bean.PhoneBrandEnum.HUAWEI;
        com.yunke.lib_common.bean.PhoneBrandEnum v4 = com.yunke.lib_common.bean.PhoneBrandEnum.MOTOROLA;
        com.yunke.lib_common.bean.PhoneBrandEnum v6 = com.yunke.lib_common.bean.PhoneBrandEnum.REALME;
        return new com.yunke.lib_common.bean.PhoneBrandEnum[] {com.yunke.lib_common.bean.PhoneBrandEnum.XIAOMI, com.yunke.lib_common.bean.PhoneBrandEnum.LENOVO});
    }

    static PhoneBrandEnum()
    {
        com.yunke.lib_common.bean.PhoneBrandEnum.XIAOMI = new com.yunke.lib_common.bean.PhoneBrandEnum("XIAOMI", 0);
        com.yunke.lib_common.bean.PhoneBrandEnum.OPPO = new com.yunke.lib_common.bean.PhoneBrandEnum("OPPO", 1);
        com.yunke.lib_common.bean.PhoneBrandEnum.HUAWEI = new com.yunke.lib_common.bean.PhoneBrandEnum("HUAWEI", 2);
        com.yunke.lib_common.bean.PhoneBrandEnum.HONOR = new com.yunke.lib_common.bean.PhoneBrandEnum("HONOR", 3);
        com.yunke.lib_common.bean.PhoneBrandEnum.MOTOROLA = new com.yunke.lib_common.bean.PhoneBrandEnum("MOTOROLA", 4);
        com.yunke.lib_common.bean.PhoneBrandEnum.MEIZU = new com.yunke.lib_common.bean.PhoneBrandEnum("MEIZU", 5);
        com.yunke.lib_common.bean.PhoneBrandEnum.REALME = new com.yunke.lib_common.bean.PhoneBrandEnum("REALME", 6);
        com.yunke.lib_common.bean.PhoneBrandEnum.VIVO = new com.yunke.lib_common.bean.PhoneBrandEnum("VIVO", 7);
        com.yunke.lib_common.bean.PhoneBrandEnum.LENOVO = new com.yunke.lib_common.bean.PhoneBrandEnum("LENOVO", 8);
        kotlin.enums.EnumEntries v0_16 = com.yunke.lib_common.bean.PhoneBrandEnum.$values();
        com.yunke.lib_common.bean.PhoneBrandEnum.$VALUES = v0_16;
        com.yunke.lib_common.bean.PhoneBrandEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_16);
        return;
    }

    private PhoneBrandEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_common.bean.PhoneBrandEnum.$ENTRIES;
    }

    public static com.yunke.lib_common.bean.PhoneBrandEnum valueOf(String p1)
    {
        return ((com.yunke.lib_common.bean.PhoneBrandEnum) Enum.valueOf(com.yunke.lib_common.bean.PhoneBrandEnum, p1));
    }

    public static com.yunke.lib_common.bean.PhoneBrandEnum[] values()
    {
        return ((com.yunke.lib_common.bean.PhoneBrandEnum[]) com.yunke.lib_common.bean.PhoneBrandEnum.$VALUES.clone());
    }
}
