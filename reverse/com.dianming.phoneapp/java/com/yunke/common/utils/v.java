package com.yunke.common.utils;
public class v {
    private static final float a = 1058642330;
    private static final float b = 1058642330;
    private static java.util.regex.Pattern c;

    static v()
    {
        com.yunke.common.utils.v.c = java.util.regex.Pattern.compile("<a.*?>.*?</a>");
        return;
    }

    public v()
    {
        return;
    }

    private static android.graphics.drawable.Drawable a(android.content.Context p1, String p2, float p3)
    {
        android.graphics.drawable.Drawable v1_1 = com.yunke.common.utils.i.f(p1, p2);
        if (v1_1 != null) {
            v1_1.setBounds(0, 0, ((int) (((float) v1_1.getIntrinsicWidth()) * p3)), ((int) (((float) v1_1.getIntrinsicHeight()) * p3)));
        }
        return v1_1;
    }

    private static com.yunke.common.utils.v$a b(String p4)
    {
        String v0_2;
        String v1_1 = 0;
        if (!p4.toLowerCase().contains("href")) {
            v0_2 = 0;
        } else {
            int v2_3 = p4.indexOf("\"");
            int v3_0 = (v2_3 + 1);
            String v0_1 = p4.indexOf("\"", v3_0);
            if (v0_1 <= v2_3) {
            } else {
                v0_2 = p4.substring(v3_0, v0_1);
            }
        }
        int v2_1 = p4.indexOf(">");
        int v3_2 = p4.indexOf("<", v2_1);
        if (v3_2 > v2_1) {
            v1_1 = p4.substring((v2_1 + 1), v3_2);
        }
        return new com.yunke.common.utils.v$a(v1_1, v0_2);
    }

    public static void c(android.content.Context p1, android.view.View p2, String p3, int p4)
    {
        com.yunke.common.utils.v.d(p1, p2, p3, p4, 1058642330);
        return;
    }

    public static void d(android.content.Context p0, android.view.View p1, String p2, int p3, float p4)
    {
        com.yunke.common.utils.v.l(p1, com.yunke.common.utils.v.i(p0, p2, p4, p3));
        return;
    }

    public static void e(android.content.Context p1, android.view.View p2, String p3, int p4)
    {
        com.yunke.common.utils.v.l(p2, com.yunke.common.utils.v.g(p1, p3, 1058642330, p4));
        return;
    }

    public static void f(android.content.Context p1, android.view.View p2, String p3, int p4, float p5)
    {
        com.yunke.common.utils.v.l(p2, com.yunke.common.utils.v.h(p1, p3, p5, p4, 0));
        return;
    }

    public static android.text.SpannableString g(android.content.Context p1, String p2, float p3, int p4)
    {
        return com.yunke.common.utils.v.h(p1, p2, 1058642330, p4, 1);
    }

    public static android.text.SpannableString h(android.content.Context p8, String p9, float p10, int p11, boolean p12)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (android.text.TextUtils.isEmpty(p9)) {
            p9 = "";
        }
        android.text.SpannableString v1_9 = com.yunke.common.utils.v.c.matcher(p9);
        while (v1_9.find()) {
            java.util.regex.Matcher v2_3 = v1_9.start();
            android.text.SpannableString v1_3 = v1_9.end();
            int v3_3 = com.yunke.common.utils.v.b(p9.substring(v2_3, v1_3));
            int v4_2 = new StringBuilder();
            v4_2.append(p9.substring(0, v2_3));
            v4_2.append(v3_3.c());
            v4_2.append(p9.substring(v1_3));
            p9 = v4_2.toString();
            v3_3.d(v2_3, (v3_3.c().length() + v2_3));
            v0_1.add(v3_3);
            v1_9 = com.yunke.common.utils.v.c.matcher(p9);
        }
        android.text.SpannableString v1_1 = new android.text.SpannableString(p9);
        java.util.regex.Matcher v2_2 = com.yunke.common.utils.i.g().matcher(p9);
        while (v2_2.find()) {
            int v3_1 = v2_2.start();
            int v5_0 = v2_2.end();
            android.graphics.drawable.Drawable v6_1 = com.yunke.common.utils.v.a(p8, p9.substring(v3_1, v5_0), p10);
            if (v6_1 != null) {
                v1_1.setSpan(new android.text.style.ImageSpan(v6_1, p11), v3_1, v5_0, 33);
            }
        }
        if (p12) {
            java.util.Iterator v8_1 = v0_1.iterator();
            while (v8_1.hasNext()) {
                com.yunke.common.utils.v$a v9_3 = ((com.yunke.common.utils.v$a) v8_1.next());
                v1_1.setSpan(v9_3, com.yunke.common.utils.v$a.b(v9_3), com.yunke.common.utils.v$a.a(v9_3), 33);
            }
        }
        return v1_1;
    }

    private static android.text.SpannableString i(android.content.Context p6, String p7, float p8, int p9)
    {
        if (android.text.TextUtils.isEmpty(p7)) {
            p7 = "";
        }
        android.text.SpannableString v0_2 = new android.text.SpannableString(p7);
        java.util.regex.Matcher v1_1 = com.yunke.common.utils.i.g().matcher(p7);
        while (v1_1.find()) {
            int v2_1 = v1_1.start();
            int v3 = v1_1.end();
            int v4_1 = com.yunke.common.utils.v.a(p6, p7.substring(v2_1, v3), p8);
            if (v4_1 != 0) {
                v0_2.setSpan(new android.text.style.ImageSpan(v4_1, p9), v2_1, v3, 33);
            }
        }
        return v0_2;
    }

    public static void j(android.content.Context p5, android.text.Editable p6, int p7, int p8)
    {
        if (p8 > null) {
            java.util.regex.Matcher v8_2 = (p8 + p7);
            if (p6.length() >= v8_2) {
                java.util.regex.Matcher v8_1 = com.yunke.common.utils.i.g().matcher(p6.subSequence(p7, v8_2));
                while (v8_1.find()) {
                    int v0_2 = (v8_1.start() + p7);
                    int v1_1 = (v8_1.end() + p7);
                    int v2_2 = com.yunke.common.utils.v.a(p5, p6.subSequence(v0_2, v1_1).toString(), 1058642330);
                    if (v2_2 != 0) {
                        p6.setSpan(new android.text.style.ImageSpan(v2_2, 0), v0_2, v1_1, 33);
                    }
                }
            }
        }
        return;
    }

    public static void k(android.content.Context p3, android.widget.TextView p4)
    {
        p4.setText(com.yunke.common.utils.v.i(p3, p4.getText().toString(), 1065353216, 0));
        return;
    }

    private static void l(android.view.View p1, android.text.SpannableString p2)
    {
        if (!(p1 instanceof android.widget.TextView)) {
            if ((p1 instanceof android.widget.EditText)) {
                ((android.widget.EditText) p1).setText(p2);
            }
            return;
        } else {
            ((android.widget.TextView) p1).setText(p2);
            return;
        }
    }
}
