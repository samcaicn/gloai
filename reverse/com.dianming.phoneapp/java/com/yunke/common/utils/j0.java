package com.yunke.common.utils;
public class j0 {

    public j0()
    {
        return;
    }

    public static String a(String p3)
    {
        if (p3.contains(" ")) {
            p3 = p3.replaceAll(" ", "");
        }
        if (p3.contains("-")) {
            p3 = p3.replaceAll("-", "");
        }
        if (p3.contains("+86")) {
            p3 = p3.replaceAll("\\+86", "");
        }
        return p3;
    }
}
