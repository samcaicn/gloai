package com.yunke.common.utils;
public class i {
    private static final String a = "emoji/";
    private static final int b = 1024;
    private static java.util.regex.Pattern c;
    private static final java.util.List d;
    private static final java.util.Map e;
    private static android.util.LruCache f;

    static i()
    {
        com.yunke.common.utils.i.d = new java.util.ArrayList();
        com.yunke.common.utils.i.e = new java.util.HashMap();
        com.yunke.common.utils.i.h(com.yunke.common.i.c().a(), "emoji/emoji.xml");
        com.yunke.common.utils.i.c = com.yunke.common.utils.i.j();
        com.yunke.common.utils.i.f = new com.yunke.common.utils.i$a(1024);
        return;
    }

    public i()
    {
        return;
    }

    static bridge synthetic java.util.List a()
    {
        return com.yunke.common.utils.i.d;
    }

    static bridge synthetic java.util.Map b()
    {
        return com.yunke.common.utils.i.e;
    }

    public static final int c()
    {
        return com.yunke.common.utils.i.d.size();
    }

    public static final android.graphics.drawable.Drawable d(android.content.Context p3, int p4)
    {
        String v4_1;
        if (p4 < null) {
            v4_1 = 0;
        } else {
            java.util.List v1 = com.yunke.common.utils.i.d;
            if (p4 >= v1.size()) {
            } else {
                v4_1 = ((com.yunke.common.utils.i$b) v1.get(p4)).a;
            }
        }
        if (v4_1 != null) {
            return com.yunke.common.utils.i.f(p3, v4_1);
        } else {
            return 0;
        }
    }

    public static final String e(int p2)
    {
        if (p2 >= null) {
            java.util.List v0 = com.yunke.common.utils.i.d;
            if (p2 < v0.size()) {
                return ((com.yunke.common.utils.i$b) v0.get(p2)).a;
            }
        }
        return 0;
    }

    public static final android.graphics.drawable.Drawable f(android.content.Context p2, String p3)
    {
        android.graphics.drawable.BitmapDrawable v3_5 = ((com.yunke.common.utils.i$b) com.yunke.common.utils.i.e.get(p3));
        if ((v3_5 != null) && (!android.text.TextUtils.isEmpty(v3_5.a))) {
            android.graphics.Bitmap v0_2 = ((android.graphics.Bitmap) com.yunke.common.utils.i.f.get(v3_5.b));
            if (v0_2 == null) {
                v0_2 = com.yunke.common.utils.i.i(p2, v3_5.b);
            }
            return new android.graphics.drawable.BitmapDrawable(p2.getResources(), v0_2);
        } else {
            return 0;
        }
    }

    public static final java.util.regex.Pattern g()
    {
        return com.yunke.common.utils.i.c;
    }

    private static final void h(android.content.Context p3, String p4)
    {
        new com.yunke.common.utils.i$c(0).a(p3, p4);
        int v3_5 = com.yunke.common.utils.i.d;
        if ((v3_5.size() % 20) != 0) {
            int v3_4 = (20 - (v3_5.size() - ((v3_5.size() / 20) * 20)));
            int v4_3 = 0;
            while (v4_3 < v3_4) {
                com.yunke.common.utils.i.d.add(new com.yunke.common.utils.i$b("", ""));
                v4_3++;
            }
        }
        return;
    }

    private static android.graphics.Bitmap i(android.content.Context p4, String p5)
    {
        int v0 = 0;
        try {
            android.graphics.Bitmap v1_2 = p4.getResources();
            android.util.LruCache v2_2 = new android.graphics.BitmapFactory$Options();
            v2_2.inDensity = 240;
            v2_2.inScreenDensity = v1_2.getDisplayMetrics().densityDpi;
            v2_2.inTargetDensity = v1_2.getDisplayMetrics().densityDpi;
            int v4_2 = p4.getAssets().open(p5);
            try {
                android.graphics.Bitmap v1_5 = android.graphics.BitmapFactory.decodeStream(v4_2, new android.graphics.Rect(), v2_2);
            } catch (Throwable v5_1) {
                v0 = v4_2;
                try {
                    if (v0 != 0) {
                        v0.close();
                    }
                } catch (java.io.IOException) {
                }
                throw v5_1;
            }
            if (v1_5 != null) {
                com.yunke.common.utils.i.f.put(p5, v1_5);
            }
            try {
                if (v4_2 != 0) {
                    v4_2.close();
                }
            } catch (java.io.IOException) {
            }
            return v1_5;
        } catch (java.io.IOException) {
            v4_2 = 0;
            try {
                if (v4_2 != 0) {
                    v4_2.close();
                }
            } catch (java.io.IOException) {
            }
            return 0;
        } catch (Throwable v5_1) {
        } catch (java.io.IOException) {
        }
    }

    private static java.util.regex.Pattern j()
    {
        return java.util.regex.Pattern.compile(com.yunke.common.utils.i.k());
    }

    private static String k()
    {
        return "\\[[^\\[]{1,10}\\]";
    }
}
