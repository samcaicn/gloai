package com.bytedance.android.live.base.model.follow;

import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* compiled from: _PlaceHolder_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a implements com.bytedance.android.tools.pbadapter.a.b<PlaceHolder> {
    public static PlaceHolder a(g gVar) throws Exception {
        PlaceHolder placeHolder = new PlaceHolder();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return placeHolder;
            }
            if (b2 == 1) {
                placeHolder.type = (int) h.c(gVar);
            } else if (b2 == 2) {
                placeHolder.msg = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final PlaceHolder decode(g gVar) throws Exception {
        return a(gVar);
    }
}
