package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerWaitingListChangeContent_ProtoDecoder implements b<LinkerWaitingListChangeContent> {
    public static LinkerWaitingListChangeContent decodeStatic(g gVar) throws Exception {
        LinkerWaitingListChangeContent linkerWaitingListChangeContent = new LinkerWaitingListChangeContent();
        long a = gVar.a();
        while (gVar.b() != -1) {
            h.f(gVar);
        }
        gVar.a(a);
        return linkerWaitingListChangeContent;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerWaitingListChangeContent decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
