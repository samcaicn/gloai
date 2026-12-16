package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LabelInfo_ProtoDecoder implements b<LabelInfo> {
    public static LabelInfo decodeStatic(g gVar) throws Exception {
        LabelInfo labelInfo = new LabelInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return labelInfo;
            }
            if (b == 1) {
                labelInfo.labelType = (int) h.c(gVar);
            } else if (b == 2) {
                labelInfo.displayType = (int) h.c(gVar);
            } else if (b == 3) {
                labelInfo.spliceabel = _SpliceLabel_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 4) {
                labelInfo.wholeLabel = m.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LabelInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
