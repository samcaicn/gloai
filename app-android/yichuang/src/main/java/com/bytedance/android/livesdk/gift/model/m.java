package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.livesdk.gift.model.a;

/* compiled from: _GameGiftData_RangeData_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class m implements com.bytedance.android.tools.pbadapter.a.b<a.b> {
    public static a.b a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        a.b bVar = new a.b();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return bVar;
            }
            if (b == 1) {
                bVar.b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 2) {
                bVar.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 3) {
                bVar.c = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a.b decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
