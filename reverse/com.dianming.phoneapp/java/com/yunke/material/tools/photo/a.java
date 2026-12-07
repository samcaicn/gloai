package com.yunke.material.tools.photo;
public class a {

    public a()
    {
        return;
    }

    public static String a(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            if ((!p2.startsWith("http://")) && ((!p2.startsWith("https://")) && (!p2.startsWith("file://")))) {
                StringBuilder v0_4 = new StringBuilder();
                v0_4.append(com.yunke.material.f0.b().c().a());
                v0_4.append(p2);
                p2 = v0_4.toString();
            }
            return p2;
        } else {
            return 0;
        }
    }

    public static String b(String p0, int p1)
    {
        if (!android.text.TextUtils.isEmpty(p0)) {
            if ((!p0.startsWith("http://")) && (!p0.startsWith("file://"))) {
                p0 = "";
            }
            return p0;
        } else {
            return 0;
        }
    }

    public static String c(String p0, Double p1)
    {
        if (!android.text.TextUtils.isEmpty(p0)) {
            if ((!p0.startsWith("http://")) && (!p0.startsWith("file://"))) {
                p0 = "";
            }
            return p0;
        } else {
            return 0;
        }
    }

    public static void d(android.app.Activity p2, android.widget.ImageView p3, String p4)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.add(p3);
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        v1_1.add(p4);
        com.yunke.material.tools.photo.a.e(p2, p3, v0_1, v1_1);
        return;
    }

    public static void e(android.app.Activity p0, android.widget.ImageView p1, java.util.ArrayList p2, java.util.ArrayList p3)
    {
        return;
    }

    public static void f(android.app.Activity p0, android.widget.ImageView p1, java.util.ArrayList p2, java.util.ArrayList p3)
    {
        return;
    }

    public static void g(android.content.Context p0, android.widget.ImageView p1, String p2, String p3)
    {
        return;
    }

    public static void h(android.app.Activity p2, String p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.material.video.player.VideoPlayerActivity);
        v0_1.putExtra("extra_video_url", p3);
        p2.startActivityForResult(v0_1, 0);
        p2.overridePendingTransition(0, 0);
        return;
    }

    public static void i(android.app.Activity p2, String p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.material.video.ExoVideoPlayerActivity);
        v0_1.putExtra("extra_video_url", p3);
        p2.startActivityForResult(v0_1, 0);
        p2.overridePendingTransition(0, 0);
        return;
    }

    public static String j(String p0)
    {
        if (!android.text.TextUtils.isEmpty(p0)) {
            return "";
        } else {
            return 0;
        }
    }
}
