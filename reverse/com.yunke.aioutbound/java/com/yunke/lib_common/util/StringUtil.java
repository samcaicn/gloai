package com.yunke.lib_common.util;
public final class StringUtil {
    public static final com.yunke.lib_common.util.StringUtil INSTANCE;

    static StringUtil()
    {
        com.yunke.lib_common.util.StringUtil.INSTANCE = new com.yunke.lib_common.util.StringUtil();
        return;
    }

    private StringUtil()
    {
        return;
    }

    public final void setTextStyle(android.widget.TextView p4, String p5, int p6, int p7, int p8, int p9)
    {
        p5.getClass();
        this = new android.text.SpannableString;
        this(p5);
        if ((p6 >= null) && (p7 < p5.length())) {
            new android.text.style.ForegroundColorSpan(p8);
            android.text.style.ForegroundColorSpan v0_0 = new android.text.style.ForegroundColorSpan(p9);
            if (p6 > null) {
                this.setSpan(new android.text.style.ForegroundColorSpan(p8), 0, p6, 33);
            }
            this.setSpan(v0_0, p6, p7, 33);
            this.setSpan(new android.text.style.ForegroundColorSpan(p8), p7, p5.length(), 33);
        }
        if (p4 != null) {
            p4.setText(this);
        }
        return;
    }

    public final void setTextStyle(android.widget.TextView p10, String p11, String p12, int p13, int p14)
    {
        p11.getClass();
        p12.getClass();
        int v5 = kotlin.text.StringsKt.z(p12, 0, 6, p11);
        this.setTextStyle(p10, p11, v5, (p12.length() + v5), p13, p14);
        return;
    }

    public final java.util.List splitString(String p4)
    {
        p4.getClass();
        if (!kotlin.text.StringsKt.q(p4, ",")) {
            if (!kotlin.text.StringsKt.q(p4, "，")) {
                java.util.ArrayList v3_1 = new java.util.ArrayList;
                v3_1();
                v3_1.add(p4);
                return v3_1;
            } else {
                return kotlin.text.StringsKt.S(p4, new String[] {"，"}), 0, 6);
            }
        } else {
            return kotlin.text.StringsKt.S(p4, new String[] {","}), 0, 6);
        }
    }

    public final java.util.List splitString(String p2, String p3)
    {
        p2.getClass();
        p3.getClass();
        if (!kotlin.text.StringsKt.q(p2, p3)) {
            java.util.ArrayList v1_3 = new java.util.ArrayList;
            v1_3();
            v1_3.add(p2);
            return v1_3;
        } else {
            return kotlin.text.StringsKt.S(p2, new String[] {p3}), 0, 6);
        }
    }
}
