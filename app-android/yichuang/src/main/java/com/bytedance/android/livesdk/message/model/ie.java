package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import java.util.ArrayList;

/* compiled from: _RoomIntroMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ie implements com.bytedance.android.tools.pbadapter.a.b<dx> {
    public static dx a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        dx dxVar = new dx();
        dxVar.d = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return dxVar;
            }
            if (b == 1) {
                dxVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                dxVar.a = com.bytedance.android.live.base.model.user.x.a(gVar);
            } else if (b == 3) {
                dxVar.b = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 4) {
                dxVar.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 5) {
                dxVar.d.add(com.bytedance.android.tools.pbadapter.a.h.d(gVar));
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final dx decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
