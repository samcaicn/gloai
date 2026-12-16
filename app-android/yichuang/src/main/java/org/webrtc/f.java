package org.webrtc;

import android.os.Build;

/* compiled from: GlReleaseThreadByPass.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f {
    public static boolean a() {
        if (Build.VERSION.SDK_INT > 18 || !"samsung".equalsIgnoreCase(Build.MANUFACTURER) || Build.MODEL == null) {
            return false;
        }
        return Build.MODEL.contains("SM-N") || Build.MODEL.contains("GT-N");
    }
}
