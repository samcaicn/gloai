package com.bytedance.android.livesdk.utils;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: StringLimitUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/utils/StringLimitUtils;", "", "()V", "ellipsisString", "", "content", "maxLength", "", "ellipsis", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.StringLimitUtils, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class StringLimitUtils {
    public static final StringLimitUtils a = new StringLimitUtils();

    private StringLimitUtils() {
    }

    public static /* synthetic */ String a(String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = "...";
        }
        return a(str, i, str2);
    }

    @JvmStatic
    public static final String a(String str, int i, String str2) {
        kotlin.jvm.internal.l.d(str, "content");
        kotlin.jvm.internal.l.d(str2, "ellipsis");
        if (str.length() <= i) {
            return str;
        }
        int codePointCount = str.codePointCount(0, str.length());
        if (codePointCount > 0) {
            int i2 = codePointCount + 1;
            for (int i3 = 1; i3 < i2; i3++) {
                int offsetByCodePoints = str.offsetByCodePoints(0, i3 - 1);
                int offsetByCodePoints2 = str.offsetByCodePoints(0, i3);
                if (offsetByCodePoints < i && offsetByCodePoints2 > i) {
                    StringBuilder sb = new StringBuilder();
                    String substring = str.substring(0, offsetByCodePoints2);
                    kotlin.jvm.internal.l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    sb.append(substring);
                    if (i3 >= codePointCount) {
                        str2 = "";
                    }
                    sb.append(str2);
                    return sb.toString();
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        String substring2 = str.substring(0, i);
        kotlin.jvm.internal.l.c(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        sb2.append(substring2);
        sb2.append(str2);
        return sb2.toString();
    }
}
