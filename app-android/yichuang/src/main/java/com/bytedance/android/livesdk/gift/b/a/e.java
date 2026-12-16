package com.bytedance.android.livesdk.gift.b.a;

import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* compiled from: _GiftRelayInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class e implements com.bytedance.android.tools.pbadapter.a.b<b> {
    public static b a(g gVar) throws Exception {
        b bVar = new b();
        bVar.d = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return bVar;
            }
            if (b == 1) {
                bVar.c = h.c(gVar);
            } else if (b == 2) {
                bVar.d.add(d.a(gVar));
            } else if (b == 3) {
                bVar.e = h.d(gVar);
            } else if (b == 6) {
                bVar.a = h.d(gVar);
            } else if (b == 7) {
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
