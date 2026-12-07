package com.yunke.rpa.util;
public class a {
    public static String a = "a";

    static a()
    {
        return;
    }

    private a()
    {
        return;
    }

    public static void a(float p7, float p8)
    {
        if (n3.d.c().b().c() != null) {
            try {
                StringBuilder v0_8 = new android.accessibilityservice.GestureDescription$Builder();
                android.graphics.Path v2_0 = new android.graphics.Path();
                v2_0.moveTo(p7, p8);
                v0_8.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v2_0, 0, 100));
                n3.d.c().b().c().dispatchGesture(v0_8.build(), 0, 0);
                return;
            } catch (StringBuilder v0_2) {
                String v7_2 = v0_2;
                StringBuilder v0_5 = new StringBuilder();
                v0_5.append("performGestureClick error: ");
                v0_5.append(v7_2);
                android.util.Log.e(com.yunke.rpa.util.a.a, v0_5.toString());
                return;
            }
        } else {
            return;
        }
    }
}
