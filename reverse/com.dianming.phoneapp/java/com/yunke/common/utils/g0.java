package com.yunke.common.utils;
public class g0 {

    public g0()
    {
        return;
    }

    public static String a(String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            StringBuffer v0_2 = new StringBuffer(p4);
            if (p4.length() <= 7) {
                if (p4.length() <= 3) {
                    p4 = v0_2.replace((p4.length() - 1), p4.length(), "*").toString();
                } else {
                    return v0_2.replace((p4.length() / 2), ((p4.length() / 2) + 1), "**").toString();
                }
            } else {
                return v0_2.replace(3, 7, "****").toString();
            }
        }
        return p4;
    }
}
