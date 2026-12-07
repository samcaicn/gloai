package com.yunke.module_auxiliary.http;
public final enum class Status extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_auxiliary.http.Status[] $VALUES;
    public static final enum com.yunke.module_auxiliary.http.Status SUCCESS;
    private final String type;

    private static final synthetic com.yunke.module_auxiliary.http.Status[] $values()
    {
        com.yunke.module_auxiliary.http.Status[] v0_1 = new com.yunke.module_auxiliary.http.Status[1];
        v0_1[0] = com.yunke.module_auxiliary.http.Status.SUCCESS;
        return v0_1;
    }

    public static Status()
    {
        com.yunke.module_auxiliary.http.Status.SUCCESS = new com.yunke.module_auxiliary.http.Status("SUCCESS", 0, "10000");
        kotlin.enums.EnumEntries v0_3 = com.yunke.module_auxiliary.http.Status.$values();
        com.yunke.module_auxiliary.http.Status.$VALUES = v0_3;
        com.yunke.module_auxiliary.http.Status.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_3);
        return;
    }

    private Status(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_auxiliary.http.Status.$ENTRIES;
    }

    public static com.yunke.module_auxiliary.http.Status valueOf(String p1)
    {
        return ((com.yunke.module_auxiliary.http.Status) Enum.valueOf(com.yunke.module_auxiliary.http.Status, p1));
    }

    public static com.yunke.module_auxiliary.http.Status[] values()
    {
        return ((com.yunke.module_auxiliary.http.Status[]) com.yunke.module_auxiliary.http.Status.$VALUES.clone());
    }

    public final String getType()
    {
        return this.type;
    }
}
