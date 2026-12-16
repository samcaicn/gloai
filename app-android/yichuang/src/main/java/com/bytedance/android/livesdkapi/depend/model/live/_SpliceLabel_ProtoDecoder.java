package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _SpliceLabel_ProtoDecoder implements b<SpliceLabel> {
    public static SpliceLabel decodeStatic(g gVar) throws Exception {
        SpliceLabel spliceLabel = new SpliceLabel();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return spliceLabel;
            }
            if (b == 1) {
                spliceLabel.text = h.d(gVar);
            } else if (b == 2) {
                spliceLabel.text_color = h.d(gVar);
            } else if (b == 3) {
                spliceLabel.background_image = m.a(gVar);
            } else if (b == 4) {
                spliceLabel.icon_image = m.a(gVar);
            } else if (b == 5) {
                spliceLabel.background_color = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final SpliceLabel decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
