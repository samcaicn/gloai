package com.bytedance.android.live.core.utils;

import android.text.TextUtils;

/* compiled from: ItemUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ab {
    public static boolean a(String str, String str2) {
        return TextUtils.equals(a(str), a(str2));
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = String.valueOf(-1L);
        }
        return !str.contains("_") ? TextUtils.concat(str, "_", String.valueOf(0L)).toString() : str;
    }
}
