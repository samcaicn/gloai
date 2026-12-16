package com.bytedance.android.livesdk.gift.b.a;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.livesdk.gift.b.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* compiled from: _GiftRelayInfo_GiftRelayRule_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class d implements com.bytedance.android.tools.pbadapter.a.b<b.a> {
    public static b.a a(g gVar) throws Exception {
        b.a aVar = new b.a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        aVar.c = (int) h.c(gVar);
                        break;
                    case 2:
                        aVar.d = m.a(gVar);
                        break;
                    case 3:
                        aVar.a = h.d(gVar);
                        break;
                    case 4:
                        aVar.e = m.a(gVar);
                        break;
                    case 5:
                        aVar.b = (int) h.c(gVar);
                        break;
                    case 6:
                        aVar.f = m.a(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return aVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b.a decode(g gVar) throws Exception {
        return a(gVar);
    }
}
