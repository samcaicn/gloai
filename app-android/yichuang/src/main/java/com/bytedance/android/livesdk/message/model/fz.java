package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import java.util.ArrayList;

/* compiled from: _GiftVoteMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fz implements com.bytedance.android.tools.pbadapter.a.b<bd> {
    public static bd a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        bd bdVar = new bd();
        bdVar.c = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return bdVar;
            }
            if (b == 1) {
                bdVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                bdVar.a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 3) {
                bdVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 4) {
                bdVar.c.add(ga.a(gVar));
            } else if (b == 5) {
                bdVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bd decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
