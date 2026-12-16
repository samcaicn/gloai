package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerCreateContent_ProtoDecoder implements b<LinkerCreateContent> {
    public static LinkerCreateContent decodeStatic(g gVar) throws Exception {
        LinkerCreateContent linkerCreateContent = new LinkerCreateContent();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return linkerCreateContent;
            }
            if (b == 1) {
                linkerCreateContent.ownerId = h.c(gVar);
            } else if (b == 2) {
                linkerCreateContent.ownerRoomId = h.c(gVar);
            } else if (b == 3) {
                linkerCreateContent.linkType = (int) h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerCreateContent decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
