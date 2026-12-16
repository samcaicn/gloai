package com.bytedance.android.livesdk.gift.platform.core.model;

import com.bytedance.android.livesdk.gift.model._DoodleTemplate_ProtoDecoder;
import com.bytedance.android.livesdk.gift.model._GiftPage_ProtoDecoder;
import com.bytedance.android.livesdk.gift.model._Gift_ProtoDecoder;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* compiled from: _GiftListResult_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class l implements b<c> {
    public static c a(g gVar) throws Exception {
        c cVar = new c();
        cVar.d = new ArrayList();
        cVar.c = new ArrayList();
        cVar.a = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return cVar;
            }
            if (b == 1) {
                cVar.b = m.a(gVar);
            } else if (b == 2) {
                cVar.a.add(_Gift_ProtoDecoder.decodeStatic(gVar));
            } else if (b == 3) {
                cVar.c.add(_GiftPage_ProtoDecoder.decodeStatic(gVar));
            } else if (b == 4) {
                cVar.d.add(_DoodleTemplate_ProtoDecoder.decodeStatic(gVar));
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c decode(g gVar) throws Exception {
        return a(gVar);
    }
}
