package com.bytedance.android.livesdkapi.broadcast;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _StampInfoExtra_ProtoDecoder implements b<StampInfoExtra> {
    public static StampInfoExtra decodeStatic(g gVar) throws Exception {
        StampInfoExtra stampInfoExtra = new StampInfoExtra();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return stampInfoExtra;
            }
            if (b == 1) {
                stampInfoExtra.customized_cover_uri = h.d(gVar);
            } else if (b == 2) {
                stampInfoExtra.review_status = h.b(gVar);
            } else if (b == 3) {
                stampInfoExtra.can_modify_cover = h.a(gVar);
            } else if (b == 4) {
                stampInfoExtra.from_review = h.a(gVar);
            } else if (b == 5) {
                stampInfoExtra.customized_cover = m.a(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final StampInfoExtra decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
