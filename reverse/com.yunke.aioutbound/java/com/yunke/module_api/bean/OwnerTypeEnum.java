package com.yunke.module_api.bean;
public final enum class OwnerTypeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.OwnerTypeEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.OwnerTypeEnum DEPARTMENT;
    public static final enum com.yunke.module_api.bean.OwnerTypeEnum ENTERPRISE;
    public static final enum com.yunke.module_api.bean.OwnerTypeEnum PERSION;
    private final int textRes;
    private final int type;

    private static final synthetic com.yunke.module_api.bean.OwnerTypeEnum[] $values()
    {
        return new com.yunke.module_api.bean.OwnerTypeEnum[] {com.yunke.module_api.bean.OwnerTypeEnum.ENTERPRISE, com.yunke.module_api.bean.OwnerTypeEnum.DEPARTMENT, com.yunke.module_api.bean.OwnerTypeEnum.PERSION});
    }

    static OwnerTypeEnum()
    {
        com.yunke.module_api.bean.OwnerTypeEnum.ENTERPRISE = new com.yunke.module_api.bean.OwnerTypeEnum("ENTERPRISE", 0, 0, com.yunke.lib_common.R$string.enterprise_tips);
        com.yunke.module_api.bean.OwnerTypeEnum.DEPARTMENT = new com.yunke.module_api.bean.OwnerTypeEnum("DEPARTMENT", 1, 1, com.yunke.lib_common.R$string.department_tips);
        com.yunke.module_api.bean.OwnerTypeEnum.PERSION = new com.yunke.module_api.bean.OwnerTypeEnum("PERSION", 2, 2, com.yunke.lib_common.R$string.personal);
        kotlin.enums.EnumEntries v0_4 = com.yunke.module_api.bean.OwnerTypeEnum.$values();
        com.yunke.module_api.bean.OwnerTypeEnum.$VALUES = v0_4;
        com.yunke.module_api.bean.OwnerTypeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_4);
        return;
    }

    private OwnerTypeEnum(String p1, int p2, int p3, int p4)
    {
        super(p1, p2);
        super.type = p3;
        super.textRes = p4;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.OwnerTypeEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.OwnerTypeEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.OwnerTypeEnum) Enum.valueOf(com.yunke.module_api.bean.OwnerTypeEnum, p1));
    }

    public static com.yunke.module_api.bean.OwnerTypeEnum[] values()
    {
        return ((com.yunke.module_api.bean.OwnerTypeEnum[]) com.yunke.module_api.bean.OwnerTypeEnum.$VALUES.clone());
    }

    public final String getText(android.content.Context p1)
    {
        p1.getClass();
        String v0_2 = p1.getString(this.textRes);
        v0_2.getClass();
        return v0_2;
    }

    public final int getTextRes()
    {
        return this.textRes;
    }

    public final int getType()
    {
        return this.type;
    }
}
