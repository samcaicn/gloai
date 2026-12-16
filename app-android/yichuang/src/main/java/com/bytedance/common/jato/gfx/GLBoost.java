package com.bytedance.common.jato.gfx;

import android.text.TextUtils;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.jato.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GLBoost {
    static native void nativePromote(int[] iArr);

    public static synchronized void a(String str) {
        synchronized (GLBoost.class) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (Jato.isInited() && d.a()) {
                String trim = str.trim();
                int[] iArr = new int[4];
                for (int i = 0; i < trim.length(); i++) {
                    if (i < 4) {
                        try {
                            iArr[i] = Integer.parseInt(String.valueOf(trim.charAt(i)));
                        } catch (Exception unused) {
                        }
                    }
                }
                nativePromote(iArr);
            }
        }
    }
}
