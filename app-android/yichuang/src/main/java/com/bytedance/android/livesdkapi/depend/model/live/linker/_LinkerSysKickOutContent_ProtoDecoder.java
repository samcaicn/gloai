package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerSysKickOutContent_ProtoDecoder implements b<LinkerSysKickOutContent> {
    public static LinkerSysKickOutContent decodeStatic(g gVar) throws Exception {
        LinkerSysKickOutContent linkerSysKickOutContent = new LinkerSysKickOutContent();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return linkerSysKickOutContent;
            }
            if (b == 1) {
                linkerSysKickOutContent.userId = h.d(gVar);
            } else if (b == 2) {
                linkerSysKickOutContent.linkmicIdStr = h.d(gVar);
            } else if (b == 3) {
                linkerSysKickOutContent.toastMsg = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerSysKickOutContent decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
