package com.bytedance.android.livesdk.gift.platform.core.utils;

import android.text.TextPaint;
import android.widget.TextView;

/* compiled from: TextHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h {
    public static void a(TextView textView, String str) {
        TextPaint paint = textView.getPaint();
        float measureText = paint.measureText(str);
        float measureText2 = paint.measureText("一二三四五一二三");
        if (measureText > measureText2) {
            while (measureText > measureText2) {
                str = a(str, 0, str.codePointCount(0, str.length()) - 1);
                measureText = paint.measureText(str);
            }
            str = str + "…";
        }
        textView.setText(str);
    }

    private static String a(String str, int i, int i2) {
        return str.substring(str.offsetByCodePoints(0, i), str.offsetByCodePoints(0, i2));
    }
}
