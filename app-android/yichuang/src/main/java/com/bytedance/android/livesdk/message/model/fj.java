package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.aa;
import com.bytedance.android.livesdkapi.message._Text_ProtoDecoder;

/* compiled from: _ControlMessage_Extra_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fj implements com.bytedance.android.tools.pbadapter.a.b<aa.a> {
    public static aa.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        aa.a aVar = new aa.a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        aVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 2:
                        aVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        aVar.c = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 4:
                        aVar.d = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 5:
                        aVar.e = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 6:
                        aVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return aVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final aa.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
