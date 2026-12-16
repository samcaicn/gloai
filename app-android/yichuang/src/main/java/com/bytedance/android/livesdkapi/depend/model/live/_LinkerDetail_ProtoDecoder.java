package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerDetail_ProtoDecoder implements b<LinkerDetail> {
    public static LinkerDetail decodeStatic(g gVar) throws Exception {
        LinkerDetail linkerDetail = new LinkerDetail();
        linkerDetail.playModes = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return linkerDetail;
            }
            if (b == 1) {
                linkerDetail.playModes.add(Long.valueOf(h.c(gVar)));
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerDetail decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
