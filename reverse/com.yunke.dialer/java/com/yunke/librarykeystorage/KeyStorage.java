package com.yunke.librarykeystorage;
public class KeyStorage {

    static KeyStorage()
    {
        System.loadLibrary("storekey");
        return;
    }

    public KeyStorage()
    {
        return;
    }

    public static native String getKeyNative(String p0);
}
