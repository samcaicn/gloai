package com.android.internal.telephony.util;

import com.android.net.module.annotation.NonNull;
import com.android.net.module.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class NetworkIdentityUtils {
    @NonNull
    public static String scrubSubscriberId(@Nullable String str) {
        if (str != null) {
            return str.substring(0, Math.min(6, str.length())) + "...";
        }
        return "null";
    }

    @Nullable
    public static String[] scrubSubscriberIds(@Nullable String[] strArr) {
        if (strArr == null) {
            return null;
        }
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            strArr2[i] = scrubSubscriberId(strArr[i]);
        }
        return strArr2;
    }
}
