package com.yunke.common.utils;
public class a0 {

    public a0()
    {
        return;
    }

    public static void a(android.content.Context p2, String p3)
    {
        android.content.Intent v0_1 = new StringBuilder();
        v0_1.append("smsto:");
        v0_1.append(p3);
        p2.startActivity(new android.content.Intent("android.intent.action.SENDTO", android.net.Uri.parse(v0_1.toString())));
        return;
    }
}
