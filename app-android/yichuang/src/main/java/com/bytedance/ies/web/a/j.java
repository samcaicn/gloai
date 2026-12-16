package com.bytedance.ies.web.a;

import android.net.Uri;
import android.os.Build;

/* compiled from: SafeUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class j {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str) {
        if (Build.VERSION.SDK_INT < 27) {
            int indexOf = str.indexOf(92);
            if (indexOf == -1) {
                return Uri.parse(str).getHost();
            }
            return Uri.parse(str.substring(0, indexOf)).getHost();
        }
        return Uri.parse(str).getHost();
    }
}
