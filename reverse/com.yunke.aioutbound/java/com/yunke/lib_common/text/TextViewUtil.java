package com.yunke.lib_common.text;
public final class TextViewUtil {
    public static final com.yunke.lib_common.text.TextViewUtil INSTANCE;

    static TextViewUtil()
    {
        com.yunke.lib_common.text.TextViewUtil.INSTANCE = new com.yunke.lib_common.text.TextViewUtil();
        return;
    }

    private TextViewUtil()
    {
        return;
    }

    public final void setTextLeftImage(android.content.Context p3, android.widget.TextView p4, int p5)
    {
        p3.getClass();
        if (p5 != 0) {
            android.graphics.drawable.Drawable v3_1 = p3.getDrawable(p5);
            if (v3_1 != null) {
                v3_1.setBounds(0, 0, v3_1.getMinimumWidth(), v3_1.getMinimumHeight());
            }
            if (p4 != null) {
                p4.setCompoundDrawables(v3_1, 0, 0, 0);
            }
        } else {
            if (p4 != null) {
                p4.setCompoundDrawables(0, 0, 0, 0);
                return;
            }
        }
        return;
    }

    public final void setTextRightImage(android.content.Context p3, android.widget.TextView p4, int p5)
    {
        p3.getClass();
        if (p5 != 0) {
            android.graphics.drawable.Drawable v3_1 = p3.getDrawable(p5);
            if (v3_1 != null) {
                v3_1.setBounds(0, 0, v3_1.getMinimumWidth(), v3_1.getMinimumHeight());
            }
            if (p4 != null) {
                p4.setCompoundDrawables(0, 0, v3_1, 0);
            }
        } else {
            if (p4 != null) {
                p4.setCompoundDrawables(0, 0, 0, 0);
                return;
            }
        }
        return;
    }

    public final android.text.SpannableString setTextStyle(android.content.Context p6, String p7, String p8)
    {
        int v2_0;
        p6.getClass();
        p7.getClass();
        p8.getClass();
        this = new android.text.SpannableString;
        this(p7);
        int v0_2 = kotlin.text.StringsKt.z(p8, 0, 6, p7);
        if (v0_2 < 0) {
            v2_0 = -1;
        } else {
            v2_0 = (p8.length() + v0_2);
        }
        if ((v0_2 >= 0) && ((p8.length() > 0) && (p8.length() < p7.length()))) {
            android.text.style.ForegroundColorSpan v8_3 = new android.text.style.ForegroundColorSpan(fn0.a(p6, com.yunke.lib_common.R$color.color_748194));
            android.text.style.ForegroundColorSpan v3_5 = new android.text.style.ForegroundColorSpan(fn0.a(p6, com.yunke.lib_common.R$color.app_theme_color));
            if (v0_2 > 0) {
                this.setSpan(v8_3, 0, v0_2, 33);
            }
            if ((v2_0 > v0_2) && (v2_0 <= p7.length())) {
                this.setSpan(v3_5, v0_2, v2_0, 33);
            }
            if (v2_0 < p7.length()) {
                this.setSpan(v8_3, v2_0, p7.length(), 33);
            }
        }
        return this;
    }

    public final void setTextTopImage(android.content.Context p3, android.widget.TextView p4, int p5)
    {
        p3.getClass();
        if (p5 != 0) {
            android.graphics.drawable.Drawable v3_1 = p3.getDrawable(p5);
            if (v3_1 != null) {
                v3_1.setBounds(0, 0, v3_1.getMinimumWidth(), v3_1.getMinimumHeight());
            }
            if (p4 != null) {
                p4.setCompoundDrawables(0, v3_1, 0, 0);
            }
        } else {
            if (p4 != null) {
                p4.setCompoundDrawables(0, 0, 0, 0);
                return;
            }
        }
        return;
    }
}
