package com.yunke.base.network;
public final enum class CustomHttpLoggingInterceptor$Level extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.base.network.CustomHttpLoggingInterceptor$Level[] $VALUES;
    public static final enum com.yunke.base.network.CustomHttpLoggingInterceptor$Level BASIC;
    public static final enum com.yunke.base.network.CustomHttpLoggingInterceptor$Level BODY;
    public static final enum com.yunke.base.network.CustomHttpLoggingInterceptor$Level HEADERS;
    public static final enum com.yunke.base.network.CustomHttpLoggingInterceptor$Level NONE;

    private static final synthetic com.yunke.base.network.CustomHttpLoggingInterceptor$Level[] $values()
    {
        return new com.yunke.base.network.CustomHttpLoggingInterceptor$Level[] {com.yunke.base.network.CustomHttpLoggingInterceptor$Level.NONE, com.yunke.base.network.CustomHttpLoggingInterceptor$Level.BASIC, com.yunke.base.network.CustomHttpLoggingInterceptor$Level.HEADERS, com.yunke.base.network.CustomHttpLoggingInterceptor$Level.BODY});
    }

    static CustomHttpLoggingInterceptor$Level()
    {
        com.yunke.base.network.CustomHttpLoggingInterceptor$Level.NONE = new com.yunke.base.network.CustomHttpLoggingInterceptor$Level("NONE", 0);
        com.yunke.base.network.CustomHttpLoggingInterceptor$Level.BASIC = new com.yunke.base.network.CustomHttpLoggingInterceptor$Level("BASIC", 1);
        com.yunke.base.network.CustomHttpLoggingInterceptor$Level.HEADERS = new com.yunke.base.network.CustomHttpLoggingInterceptor$Level("HEADERS", 2);
        com.yunke.base.network.CustomHttpLoggingInterceptor$Level.BODY = new com.yunke.base.network.CustomHttpLoggingInterceptor$Level("BODY", 3);
        kotlin.enums.a v0_5 = com.yunke.base.network.CustomHttpLoggingInterceptor$Level.$values();
        com.yunke.base.network.CustomHttpLoggingInterceptor$Level.$VALUES = v0_5;
        com.yunke.base.network.CustomHttpLoggingInterceptor$Level.$ENTRIES = kotlin.enums.b.a(v0_5);
        return;
    }

    private CustomHttpLoggingInterceptor$Level(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.base.network.CustomHttpLoggingInterceptor$Level.$ENTRIES;
    }

    public static com.yunke.base.network.CustomHttpLoggingInterceptor$Level valueOf(String p1)
    {
        return ((com.yunke.base.network.CustomHttpLoggingInterceptor$Level) Enum.valueOf(com.yunke.base.network.CustomHttpLoggingInterceptor$Level, p1));
    }

    public static com.yunke.base.network.CustomHttpLoggingInterceptor$Level[] values()
    {
        return ((com.yunke.base.network.CustomHttpLoggingInterceptor$Level[]) com.yunke.base.network.CustomHttpLoggingInterceptor$Level.$VALUES.clone());
    }
}
