package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.bm;
import java.util.ArrayList;

/* compiled from: _LinkMicArmiesMessage_UserArmies_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gi implements com.bytedance.android.tools.pbadapter.a.b<bm.a> {
    public static bm.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        bm.a aVar = new bm.a();
        aVar.a = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return aVar;
            }
            if (b == 1) {
                aVar.a.add(gj.a(gVar));
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bm.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
