package android.ss.com.vboost;

import android.text.TextUtils;

/* compiled from: VoRomUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class j {
    public static boolean a() {
        String a2 = android.ss.com.vboost.e.d.a("ro.vivo.os.name");
        return !TextUtils.isEmpty(a2) && a2.toLowerCase().contains("funtouch");
    }
}
