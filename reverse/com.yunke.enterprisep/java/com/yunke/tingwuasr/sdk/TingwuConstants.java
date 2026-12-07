package com.yunke.tingwuasr.sdk;
public final class TingwuConstants {
    public static final String ENDPOINT = "https://tingwu.cn-beijing.aliyuncs.com";
    public static final com.yunke.tingwuasr.sdk.TingwuConstants INSTANCE;

    public static TingwuConstants()
    {
        com.yunke.tingwuasr.sdk.TingwuConstants.INSTANCE = new com.yunke.tingwuasr.sdk.TingwuConstants();
        return;
    }

    private TingwuConstants()
    {
        return;
    }
}
