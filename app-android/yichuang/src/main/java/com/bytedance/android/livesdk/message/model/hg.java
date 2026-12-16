package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import java.util.ArrayList;

/* compiled from: _LinkerContributeMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hg implements com.bytedance.android.tools.pbadapter.a.b<cg> {
    public static cg a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        cg cgVar = new cg();
        cgVar.e = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        cgVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        cgVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        cgVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 4:
                        cgVar.c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        cgVar.e.add(hh.a(gVar));
                        break;
                    case 6:
                        cgVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        cgVar.f = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return cgVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final cg decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
