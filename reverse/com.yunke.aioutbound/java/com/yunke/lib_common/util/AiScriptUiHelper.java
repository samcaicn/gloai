package com.yunke.lib_common.util;
public final class AiScriptUiHelper {
    public static final com.yunke.lib_common.util.AiScriptUiHelper INSTANCE;

    static AiScriptUiHelper()
    {
        com.yunke.lib_common.util.AiScriptUiHelper.INSTANCE = new com.yunke.lib_common.util.AiScriptUiHelper();
        return;
    }

    private AiScriptUiHelper()
    {
        return;
    }

    public static synthetic void a(android.widget.TextView p0, String p1)
    {
        com.yunke.lib_common.util.AiScriptUiHelper.applyGradientTitle$lambda$0$0(p0, p1);
        return;
    }

    private static final void applyGradientTitle$lambda$0$0(android.widget.TextView p9, String p10)
    {
        float v4 = p9.getPaint().measureText(p10);
        android.text.TextPaint v10_1 = p9.getPaint();
        int v0_1 = fn0.a(p9.getContext(), com.yunke.lib_common.R$color.color_1677FF);
        int v2_1 = fn0.a(p9.getContext(), com.yunke.lib_common.R$color.color_9452FF);
        float[] v7 = new float[2];
        v7 = {1050253722, 1065353216};
        v10_1.setShader(new android.graphics.LinearGradient(0, 0, v4, 0, new int[] {v0_1, v2_1}), v7, android.graphics.Shader$TileMode.CLAMP));
        p9.invalidate();
        return;
    }

    public final void applyGradientTitle(android.widget.TextView p2, String p3)
    {
        p3.getClass();
        if (p2 != null) {
            p2.setText(p3);
            this = new j;
            this(p2, 1, p3);
            p2.post(this);
        }
        return;
    }

    public final CharSequence buildCharCounter(int p4, int p5, android.content.Context p6)
    {
        p6.getClass();
        int v3_0 = new StringBuilder;
        v3_0();
        v3_0.append(p4);
        v3_0.append("/");
        v3_0.append(p5);
        int v3_2 = v3_0.toString();
        int v4_1 = kotlin.text.StringsKt.y(v3_2, 47, 0, 6);
        android.text.SpannableString v5_3 = new android.text.SpannableString(v3_2);
        v5_3.setSpan(new android.text.style.ForegroundColorSpan(fn0.a(p6, com.yunke.lib_common.R$color.color_2073FF)), 0, v4_1, 33);
        v5_3.setSpan(new android.text.style.ForegroundColorSpan(fn0.a(p6, com.yunke.lib_common.R$color.color_9EAABA)), v4_1, v3_2.length(), 33);
        return v5_3;
    }

    public final CharSequence buildStepIndicator(int p4, int p5, android.content.Context p6)
    {
        p6.getClass();
        int v3_0 = new StringBuilder;
        v3_0();
        v3_0.append(p4);
        v3_0.append("/");
        v3_0.append(p5);
        int v3_2 = v3_0.toString();
        android.text.SpannableString v4_1 = new android.text.SpannableString(v3_2);
        v4_1.setSpan(new android.text.style.ForegroundColorSpan(fn0.a(p6, com.yunke.lib_common.R$color.color_2073FF)), 0, 1, 33);
        v4_1.setSpan(new android.text.style.ForegroundColorSpan(fn0.a(p6, com.yunke.lib_common.R$color.color_909DB1)), 1, v3_2.length(), 33);
        return v4_1;
    }
}
