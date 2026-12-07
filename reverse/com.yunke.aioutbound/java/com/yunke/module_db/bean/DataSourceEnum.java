package com.yunke.module_db.bean;
public final enum class DataSourceEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_db.bean.DataSourceEnum[] $VALUES;
    public static final enum com.yunke.module_db.bean.DataSourceEnum LOCAL;
    public static final enum com.yunke.module_db.bean.DataSourceEnum SERVER;

    private static final synthetic com.yunke.module_db.bean.DataSourceEnum[] $values()
    {
        return new com.yunke.module_db.bean.DataSourceEnum[] {com.yunke.module_db.bean.DataSourceEnum.LOCAL, com.yunke.module_db.bean.DataSourceEnum.SERVER});
    }

    static DataSourceEnum()
    {
        com.yunke.module_db.bean.DataSourceEnum.LOCAL = new com.yunke.module_db.bean.DataSourceEnum("LOCAL", 0);
        com.yunke.module_db.bean.DataSourceEnum.SERVER = new com.yunke.module_db.bean.DataSourceEnum("SERVER", 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.module_db.bean.DataSourceEnum.$values();
        com.yunke.module_db.bean.DataSourceEnum.$VALUES = v0_1;
        com.yunke.module_db.bean.DataSourceEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_1);
        return;
    }

    private DataSourceEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_db.bean.DataSourceEnum.$ENTRIES;
    }

    public static com.yunke.module_db.bean.DataSourceEnum valueOf(String p1)
    {
        return ((com.yunke.module_db.bean.DataSourceEnum) Enum.valueOf(com.yunke.module_db.bean.DataSourceEnum, p1));
    }

    public static com.yunke.module_db.bean.DataSourceEnum[] values()
    {
        return ((com.yunke.module_db.bean.DataSourceEnum[]) com.yunke.module_db.bean.DataSourceEnum.$VALUES.clone());
    }

    public final int getType()
    {
        int v2_3 = com.yunke.module_db.bean.DataSourceEnum$WhenMappings.$EnumSwitchMapping$0[this.ordinal()];
        if (v2_3 == 1) {
            return 0;
        } else {
            if (v2_3 != 2) {
                wq1.q();
                return 0;
            } else {
                return 1;
            }
        }
    }
}
