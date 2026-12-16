package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.bm;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: _LinkMicArmiesMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gh implements com.bytedance.android.tools.pbadapter.a.b<bm> {
    public static bm a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        bm bmVar = new bm();
        bmVar.c = new ArrayList();
        bmVar.b = new HashMap();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                bmVar.a();
                return bmVar;
            }
            if (b == 1) {
                bmVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                long a2 = gVar.a();
                String str = null;
                bm.a aVar = null;
                while (true) {
                    int b2 = gVar.b();
                    if (b2 == -1) {
                        break;
                    }
                    if (b2 == 1) {
                        str = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                    } else if (b2 == 2) {
                        aVar = gi.a(gVar);
                    }
                }
                gVar.a(a2);
                if (str == null) {
                    throw new IllegalStateException("Map key must not be null!");
                }
                if (aVar == null) {
                    throw new IllegalStateException("Map value must not be null!");
                }
                bmVar.b.put(str, aVar);
            } else if (b == 3) {
                bmVar.c.add(gi.a(gVar));
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bm decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
