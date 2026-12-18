package com.bytedance.android.live.core.utils.b_.a_;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.ar;

/* compiled from: Hisense.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b implements com.bytedance.android.live.core.utils.b_.c {
    @Override // com.bytedance.android.live.core.utils.b_.c
    public boolean a(Context context) {
        try {
            String a2 = ar.a("ro.hmct.notch_height");
            String a3 = ar.a("ro.hmct.notch_width");
            if (TextUtils.equals(a2.trim(), "0") || TextUtils.isEmpty(a2.trim()) || TextUtils.equals(a3.trim(), "0")) {
                return false;
            }
            return !TextUtils.isEmpty(a3.trim());
        } catch (Exception unused) {
            return false;
        }
    }
}
