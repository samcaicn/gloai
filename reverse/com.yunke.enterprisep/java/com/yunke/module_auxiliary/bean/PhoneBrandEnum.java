package com.yunke.module_auxiliary.bean;
public final enum class PhoneBrandEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_auxiliary.bean.PhoneBrandEnum[] $VALUES;
    public static final enum com.yunke.module_auxiliary.bean.PhoneBrandEnum HUAWEI;
    public static final enum com.yunke.module_auxiliary.bean.PhoneBrandEnum MOTOROLA;
    public static final enum com.yunke.module_auxiliary.bean.PhoneBrandEnum OPPO;
    public static final enum com.yunke.module_auxiliary.bean.PhoneBrandEnum REALME;
    public static final enum com.yunke.module_auxiliary.bean.PhoneBrandEnum XIAOMI;

    private static final synthetic com.yunke.module_auxiliary.bean.PhoneBrandEnum[] $values()
    {
        com.yunke.module_auxiliary.bean.PhoneBrandEnum[] v0_1 = new com.yunke.module_auxiliary.bean.PhoneBrandEnum[5];
        v0_1[0] = com.yunke.module_auxiliary.bean.PhoneBrandEnum.XIAOMI;
        v0_1[1] = com.yunke.module_auxiliary.bean.PhoneBrandEnum.OPPO;
        v0_1[2] = com.yunke.module_auxiliary.bean.PhoneBrandEnum.HUAWEI;
        v0_1[3] = com.yunke.module_auxiliary.bean.PhoneBrandEnum.MOTOROLA;
        v0_1[4] = com.yunke.module_auxiliary.bean.PhoneBrandEnum.REALME;
        return v0_1;
    }

    public static PhoneBrandEnum()
    {
        com.yunke.module_auxiliary.bean.PhoneBrandEnum.XIAOMI = new com.yunke.module_auxiliary.bean.PhoneBrandEnum("XIAOMI", 0);
        com.yunke.module_auxiliary.bean.PhoneBrandEnum.OPPO = new com.yunke.module_auxiliary.bean.PhoneBrandEnum("OPPO", 1);
        com.yunke.module_auxiliary.bean.PhoneBrandEnum.HUAWEI = new com.yunke.module_auxiliary.bean.PhoneBrandEnum("HUAWEI", 2);
        com.yunke.module_auxiliary.bean.PhoneBrandEnum.MOTOROLA = new com.yunke.module_auxiliary.bean.PhoneBrandEnum("MOTOROLA", 3);
        com.yunke.module_auxiliary.bean.PhoneBrandEnum.REALME = new com.yunke.module_auxiliary.bean.PhoneBrandEnum("REALME", 4);
        kotlin.enums.EnumEntries v0_7 = com.yunke.module_auxiliary.bean.PhoneBrandEnum.$values();
        com.yunke.module_auxiliary.bean.PhoneBrandEnum.$VALUES = v0_7;
        com.yunke.module_auxiliary.bean.PhoneBrandEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_7);
        return;
    }

    private PhoneBrandEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_auxiliary.bean.PhoneBrandEnum.$ENTRIES;
    }

    public static com.yunke.module_auxiliary.bean.PhoneBrandEnum valueOf(String p1)
    {
        return ((com.yunke.module_auxiliary.bean.PhoneBrandEnum) Enum.valueOf(com.yunke.module_auxiliary.bean.PhoneBrandEnum, p1));
    }

    public static com.yunke.module_auxiliary.bean.PhoneBrandEnum[] values()
    {
        return ((com.yunke.module_auxiliary.bean.PhoneBrandEnum[]) com.yunke.module_auxiliary.bean.PhoneBrandEnum.$VALUES.clone());
    }
}
