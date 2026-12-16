package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _OfficialChannelForAnchorMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hp implements com.bytedance.android.tools.pbadapter.a.b<cx> {
    public static cx a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        cx cxVar = new cx();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        cxVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        cxVar.a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        cxVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        cxVar.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 5:
                        cxVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        cxVar.e = com.bytedance.android.live.base.model.user.x.a(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return cxVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final cx decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
