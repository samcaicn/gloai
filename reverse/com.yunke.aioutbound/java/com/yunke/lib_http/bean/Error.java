package com.yunke.lib_http.bean;
public final enum class Error extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_http.bean.Error[] $VALUES;
    public static final enum com.yunke.lib_http.bean.Error NETWORK_ERROR;
    public static final enum com.yunke.lib_http.bean.Error PARSE_ERROR;
    public static final enum com.yunke.lib_http.bean.Error SSL_ERROR;
    public static final enum com.yunke.lib_http.bean.Error TIMEOUT_ERROR;
    public static final enum com.yunke.lib_http.bean.Error UNKNOWN;
    private final int code;
    private final String err;

    private static final synthetic com.yunke.lib_http.bean.Error[] $values()
    {
        return new com.yunke.lib_http.bean.Error[] {com.yunke.lib_http.bean.Error.UNKNOWN, com.yunke.lib_http.bean.Error.PARSE_ERROR, com.yunke.lib_http.bean.Error.NETWORK_ERROR, com.yunke.lib_http.bean.Error.SSL_ERROR, com.yunke.lib_http.bean.Error.TIMEOUT_ERROR});
    }

    static Error()
    {
        com.yunke.lib_http.bean.Error.UNKNOWN = new com.yunke.lib_http.bean.Error("UNKNOWN", 0, 1000, "请求失败，请稍后再试");
        com.yunke.lib_http.bean.Error.PARSE_ERROR = new com.yunke.lib_http.bean.Error("PARSE_ERROR", 1, 1001, "解析错误，请稍后再试");
        com.yunke.lib_http.bean.Error.NETWORK_ERROR = new com.yunke.lib_http.bean.Error("NETWORK_ERROR", 2, 1002, "网络连接错误，请稍后重试");
        com.yunke.lib_http.bean.Error.SSL_ERROR = new com.yunke.lib_http.bean.Error("SSL_ERROR", 3, 1004, "证书出错，请稍后再试");
        com.yunke.lib_http.bean.Error.TIMEOUT_ERROR = new com.yunke.lib_http.bean.Error("TIMEOUT_ERROR", 4, 1006, "网络连接超时，请稍后重试");
        kotlin.enums.EnumEntries v0_8 = com.yunke.lib_http.bean.Error.$values();
        com.yunke.lib_http.bean.Error.$VALUES = v0_8;
        com.yunke.lib_http.bean.Error.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_8);
        return;
    }

    private Error(String p1, int p2, int p3, String p4)
    {
        super(p1, p2);
        super.code = p3;
        super.err = p4;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_http.bean.Error.$ENTRIES;
    }

    public static com.yunke.lib_http.bean.Error valueOf(String p1)
    {
        return ((com.yunke.lib_http.bean.Error) Enum.valueOf(com.yunke.lib_http.bean.Error, p1));
    }

    public static com.yunke.lib_http.bean.Error[] values()
    {
        return ((com.yunke.lib_http.bean.Error[]) com.yunke.lib_http.bean.Error.$VALUES.clone());
    }

    public final String getKey()
    {
        return String.valueOf(this.code);
    }

    public final String getValue()
    {
        return this.err;
    }
}
