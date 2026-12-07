package com.yunke.util;
public class h {
    public String a;
    public String b;
    public int c;

    public h()
    {
        this.a = "";
        this.b = "";
        return;
    }

    private static void a(android.view.accessibility.AccessibilityNodeInfo p4, StringBuilder p5)
    {
        if (p4 != null) {
            int v0_5;
            android.view.accessibility.AccessibilityNodeInfo v1_0 = 0;
            if (p4.getText() == null) {
                v0_5 = 0;
            } else {
                v0_5 = p4.getText().toString();
            }
            if (!android.text.TextUtils.isEmpty(v0_5)) {
                p5.append(v0_5);
                p5.append("|");
            }
            if (p4.getContentDescription() != null) {
                v1_0 = p4.getContentDescription().toString();
            }
            if (!android.text.TextUtils.isEmpty(v1_0)) {
                p5.append(v1_0);
                p5.append("|");
            }
            int v0_4 = 0;
            while (v0_4 < p4.getChildCount()) {
                com.yunke.util.h.a(p4.getChild(v0_4), p5);
                v0_4++;
            }
        }
        return;
    }

    public static String b(android.view.accessibility.AccessibilityNodeInfo p1)
    {
        StringBuilder v0_1 = new StringBuilder();
        com.yunke.util.h.a(p1, v0_1);
        return v0_1.toString();
    }

    public boolean c()
    {
        if (this.b.equals(this.a)) {
            this.c = (this.c + 1);
        }
        this.a = this.b;
        if (this.c >= 3) {
            return 0;
        } else {
            return 1;
        }
    }
}
