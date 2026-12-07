package com.yunke.auxiliary.http;
public final enum class Status extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.auxiliary.http.Status[] $VALUES;
    public static final enum com.yunke.auxiliary.http.Status SUCCESS;
    private final String type;

    private static final synthetic com.yunke.auxiliary.http.Status[] $values()
    {
        return new com.yunke.auxiliary.http.Status[] {com.yunke.auxiliary.http.Status.SUCCESS});
    }

    static Status()
    {
        com.yunke.auxiliary.http.Status.SUCCESS = new com.yunke.auxiliary.http.Status("SUCCESS", 0, "10000");
        kotlin.enums.EnumEntries v0_3 = com.yunke.auxiliary.http.Status.$values();
        com.yunke.auxiliary.http.Status.$VALUES = v0_3;
        com.yunke.auxiliary.http.Status.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(((Enum[]) v0_3));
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
        return com.yunke.auxiliary.http.Status.$ENTRIES;
    }

    public static com.yunke.auxiliary.http.Status valueOf(String p1)
    {
        return ((com.yunke.auxiliary.http.Status) Enum.valueOf(com.yunke.auxiliary.http.Status, p1));
    }

    public static com.yunke.auxiliary.http.Status[] values()
    {
        return ((com.yunke.auxiliary.http.Status[]) com.yunke.auxiliary.http.Status.$VALUES.clone());
    }

    public final String getType()
    {
        return this.type;
    }
}
