package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _InviterRivalExtra_ProtoDecoder implements b<InviterRivalExtra> {
    public static InviterRivalExtra decodeStatic(g gVar) throws Exception {
        InviterRivalExtra inviterRivalExtra = new InviterRivalExtra();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return inviterRivalExtra;
            }
            if (b == 1) {
                inviterRivalExtra.textType = (int) h.c(gVar);
            } else if (b == 2) {
                inviterRivalExtra.text = h.d(gVar);
            } else if (b == 3) {
                inviterRivalExtra.label = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final InviterRivalExtra decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
