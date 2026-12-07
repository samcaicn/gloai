package com.yunke.common.utils;
public class b {

    public b()
    {
        return;
    }

    public static void a(android.content.Context p2, String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            if ((!p3.startsWith("http://")) && (!p3.startsWith("https://"))) {
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("http://");
                v1_1.append(p3);
                p3 = v1_1.toString();
            }
            android.content.Intent v0_2 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(p3));
            v0_2.addFlags(268435456);
            p2.startActivity(v0_2);
            return;
        } else {
            return;
        }
    }
}
