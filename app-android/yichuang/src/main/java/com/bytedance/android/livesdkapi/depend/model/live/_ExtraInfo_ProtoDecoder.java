package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _ExtraInfo_ProtoDecoder implements b<ExtraInfo> {
    public static ExtraInfo decodeStatic(g gVar) throws Exception {
        ExtraInfo extraInfo = new ExtraInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return extraInfo;
            }
            if (b == 1) {
                extraInfo.isSandbox = h.a(gVar);
            } else if (b == 4) {
                extraInfo.xiguaUid = h.c(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final ExtraInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
