package com.yunke.helper;
public class LibSecurity {

    static LibSecurity()
    {
        System.loadLibrary("security");
        return;
    }

    public LibSecurity()
    {
        return;
    }

    public static native String getDesDecryptKey();

    public static native String getDesEncryptIv();

    public static native String getDesEncryptKey();

    public static native String getEncryptVipKey(String p0);

    public static native String stringFromJNI();
}
