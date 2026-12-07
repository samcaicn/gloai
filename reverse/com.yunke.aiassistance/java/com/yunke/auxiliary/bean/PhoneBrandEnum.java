package com.yunke.auxiliary.bean;
public final enum class PhoneBrandEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.auxiliary.bean.PhoneBrandEnum[] $VALUES;
    public static final enum com.yunke.auxiliary.bean.PhoneBrandEnum HUAWEI;
    public static final enum com.yunke.auxiliary.bean.PhoneBrandEnum MOTOROLA;
    public static final enum com.yunke.auxiliary.bean.PhoneBrandEnum OPPO;
    public static final enum com.yunke.auxiliary.bean.PhoneBrandEnum REALME;
    public static final enum com.yunke.auxiliary.bean.PhoneBrandEnum XIAOMI;

    private static final synthetic com.yunke.auxiliary.bean.PhoneBrandEnum[] $values()
    {
        return new com.yunke.auxiliary.bean.PhoneBrandEnum[] {com.yunke.auxiliary.bean.PhoneBrandEnum.XIAOMI, com.yunke.auxiliary.bean.PhoneBrandEnum.OPPO, com.yunke.auxiliary.bean.PhoneBrandEnum.HUAWEI, com.yunke.auxiliary.bean.PhoneBrandEnum.MOTOROLA, com.yunke.auxiliary.bean.PhoneBrandEnum.REALME});
    }

    static PhoneBrandEnum()
    {
        com.yunke.auxiliary.bean.PhoneBrandEnum.XIAOMI = new com.yunke.auxiliary.bean.PhoneBrandEnum("XIAOMI", 0);
        com.yunke.auxiliary.bean.PhoneBrandEnum.OPPO = new com.yunke.auxiliary.bean.PhoneBrandEnum("OPPO", 1);
        com.yunke.auxiliary.bean.PhoneBrandEnum.HUAWEI = new com.yunke.auxiliary.bean.PhoneBrandEnum("HUAWEI", 2);
        com.yunke.auxiliary.bean.PhoneBrandEnum.MOTOROLA = new com.yunke.auxiliary.bean.PhoneBrandEnum("MOTOROLA", 3);
        com.yunke.auxiliary.bean.PhoneBrandEnum.REALME = new com.yunke.auxiliary.bean.PhoneBrandEnum("REALME", 4);
        kotlin.enums.EnumEntries v0_7 = com.yunke.auxiliary.bean.PhoneBrandEnum.$values();
        com.yunke.auxiliary.bean.PhoneBrandEnum.$VALUES = v0_7;
        com.yunke.auxiliary.bean.PhoneBrandEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(((Enum[]) v0_7));
        return;
    }

    private PhoneBrandEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.auxiliary.bean.PhoneBrandEnum.$ENTRIES;
    }

    public static com.yunke.auxiliary.bean.PhoneBrandEnum valueOf(String p1)
    {
        return ((com.yunke.auxiliary.bean.PhoneBrandEnum) Enum.valueOf(com.yunke.auxiliary.bean.PhoneBrandEnum, p1));
    }

    public static com.yunke.auxiliary.bean.PhoneBrandEnum[] values()
    {
        return ((com.yunke.auxiliary.bean.PhoneBrandEnum[]) com.yunke.auxiliary.bean.PhoneBrandEnum.$VALUES.clone());
    }
}
