package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _StreamUrlExtra_SrConfig_ProtoDecoder implements b<StreamUrlExtra.SrConfig> {
    public static StreamUrlExtra.SrConfig decodeStatic(g gVar) throws Exception {
        StreamUrlExtra.SrConfig srConfig = new StreamUrlExtra.SrConfig();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return srConfig;
            }
            if (b == 1) {
                srConfig.enabled = h.a(gVar);
            } else if (b == 2) {
                srConfig.strength = (int) h.c(gVar);
            } else if (b == 3) {
                srConfig.antiAlias = h.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final StreamUrlExtra.SrConfig decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
