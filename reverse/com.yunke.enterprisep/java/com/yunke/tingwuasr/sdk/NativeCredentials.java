package com.yunke.tingwuasr.sdk;
public final class NativeCredentials {
    public static final com.yunke.tingwuasr.sdk.NativeCredentials INSTANCE;

    public static NativeCredentials()
    {
        com.yunke.tingwuasr.sdk.NativeCredentials.INSTANCE = new com.yunke.tingwuasr.sdk.NativeCredentials();
        System.loadLibrary("tingwu-credentials");
        return;
    }

    private NativeCredentials()
    {
        return;
    }

    public static final native String getAccessKeyId();

    public static final native String getAccessKeySecret();

    public static final native String getAppKey();
}
