package com.bytedance.android.live.core.verify.c;

import com.bytedance.android.live.core.verify.c.verify.CertVerifyStrategy;
import com.bytedance.android.live.core.verify.c.verify.OcrVerifyStrategy;

/* compiled from: VerifyStrategyFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {
    public static b a(int i) {
        if (i == 0) {
            return new b(new OcrVerifyStrategy());
        }
        if (i != 1) {
            return null;
        }
        return new b(new CertVerifyStrategy());
    }
}
