package com.yunke.material;
public class d {

    public d()
    {
        return;
    }

    public static void a(android.app.Activity p2, String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            if ((!p3.startsWith("http://")) && (!p3.startsWith("https://"))) {
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("http://");
                v1_1.append(p3);
                p3 = v1_1.toString();
            }
            p2.startActivity(new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(p3)));
            return;
        } else {
            return;
        }
    }
}
