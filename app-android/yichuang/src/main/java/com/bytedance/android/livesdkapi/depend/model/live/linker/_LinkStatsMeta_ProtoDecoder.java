package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkStatsMeta_ProtoDecoder implements b<LinkStatsMeta> {
    public static LinkStatsMeta decodeStatic(g gVar) throws Exception {
        LinkStatsMeta linkStatsMeta = new LinkStatsMeta();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return linkStatsMeta;
            }
            if (b == 2) {
                linkStatsMeta.battleDisplayEntrance = h.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkStatsMeta decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
