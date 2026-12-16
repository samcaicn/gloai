package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _PatternRef_ProtoDecoder implements b<PatternRef> {
    public static PatternRef decodeStatic(g gVar) throws Exception {
        PatternRef patternRef = new PatternRef();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return patternRef;
            }
            if (b == 1) {
                patternRef.key = h.d(gVar);
            } else if (b == 2) {
                patternRef.defaultPattern = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final PatternRef decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
