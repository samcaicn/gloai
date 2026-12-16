package com.bytedance.android.live.core.utils;

import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;

/* compiled from: SpannableStringUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ap {
    public static SpannableString a(String str, float f, int i, int i2) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new RelativeSizeSpan(f), i, i2, 18);
        return spannableString;
    }
}
