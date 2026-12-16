package com.facebook.soloader;

import android.os.Trace;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class Api18TraceUtils {
    Api18TraceUtils() {
    }

    public static void a(String str, @Nullable String str2, String str3) {
        String str4 = str + str2 + str3;
        if (str4.length() > 127 && str2 != null) {
            str4 = str + str2.substring(0, (RoomErrorKt.ERROR_CODE_SECRET_USER - str.length()) - str3.length()) + str3;
        }
        Trace.beginSection(str4);
    }

    public static void a() {
        Trace.endSection();
    }
}
