package com.bytedance.android.live.emoji;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: EmojiViewHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static Pattern f4180a = Pattern.compile("(\\[)([^\\[\\]]+)(])");

    public static String[] a(String str, String str2, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split(str2, i);
    }
}
