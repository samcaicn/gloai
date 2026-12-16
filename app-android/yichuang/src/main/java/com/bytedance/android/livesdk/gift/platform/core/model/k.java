package com.bytedance.android.livesdk.gift.platform.core.model;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* compiled from: _GiftGroupCount_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class k implements b<b> {
    public static b a(g gVar) throws Exception {
        b bVar = new b();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return bVar;
            }
            if (b == 1) {
                bVar.a = h.b(gVar);
            } else if (b == 2) {
                bVar.b = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b decode(g gVar) throws Exception {
        return a(gVar);
    }
}
