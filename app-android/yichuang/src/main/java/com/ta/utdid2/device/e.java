package com.ta.utdid2.device;

import com.ta.utdid2.a.a.f;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class e {
    public String d(String str) {
        return com.ta.utdid2.a.a.a.b(str);
    }

    public String e(String str) {
        String b = com.ta.utdid2.a.a.a.b(str);
        if (!f.isEmpty(b)) {
            try {
                return new String(com.ta.utdid2.a.a.b.decode(b, 0));
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
