package com.yunke.lib_http.enums;
public final enum class Status extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_http.enums.Status[] $VALUES;
    public static final enum com.yunke.lib_http.enums.Status SUCCESS;
    public static final enum com.yunke.lib_http.enums.Status TOKEN_ERROR;
    private final String type;

    private static final synthetic com.yunke.lib_http.enums.Status[] $values()
    {
        return new com.yunke.lib_http.enums.Status[] {com.yunke.lib_http.enums.Status.SUCCESS, com.yunke.lib_http.enums.Status.TOKEN_ERROR});
    }

    static Status()
    {
        com.yunke.lib_http.enums.Status.SUCCESS = new com.yunke.lib_http.enums.Status("SUCCESS", 0, "10000");
        com.yunke.lib_http.enums.Status.TOKEN_ERROR = new com.yunke.lib_http.enums.Status("TOKEN_ERROR", 1, "-10000");
        kotlin.enums.EnumEntries v0_2 = com.yunke.lib_http.enums.Status.$values();
        com.yunke.lib_http.enums.Status.$VALUES = v0_2;
        com.yunke.lib_http.enums.Status.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_2);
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
        return com.yunke.lib_http.enums.Status.$ENTRIES;
    }

    public static com.yunke.lib_http.enums.Status valueOf(String p1)
    {
        return ((com.yunke.lib_http.enums.Status) Enum.valueOf(com.yunke.lib_http.enums.Status, p1));
    }

    public static com.yunke.lib_http.enums.Status[] values()
    {
        return ((com.yunke.lib_http.enums.Status[]) com.yunke.lib_http.enums.Status.$VALUES.clone());
    }

    public final String getType()
    {
        return this.type;
    }
}
