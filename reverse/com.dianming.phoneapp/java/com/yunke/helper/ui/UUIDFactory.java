package com.yunke.helper.ui;
public class UUIDFactory {

    public UUIDFactory()
    {
        return;
    }

    public static String a()
    {
        return java.util.UUID.randomUUID().toString().replaceAll("[-]", "").toUpperCase();
    }
}
