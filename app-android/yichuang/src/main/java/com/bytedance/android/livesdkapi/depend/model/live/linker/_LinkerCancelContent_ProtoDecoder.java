package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerCancelContent_ProtoDecoder implements b<LinkerCancelContent> {
    public static LinkerCancelContent decodeStatic(g gVar) throws Exception {
        LinkerCancelContent linkerCancelContent = new LinkerCancelContent();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return linkerCancelContent;
            }
            if (b == 1) {
                linkerCancelContent.fromUserId = h.d(gVar);
            } else if (b == 2) {
                linkerCancelContent.toUserId = h.d(gVar);
            } else if (b == 3) {
                linkerCancelContent.cancelType = h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerCancelContent decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
