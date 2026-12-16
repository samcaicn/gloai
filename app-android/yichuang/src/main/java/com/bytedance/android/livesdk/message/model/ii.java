package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _RoomNotifyMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ii implements com.bytedance.android.tools.pbadapter.a.b<dz> {
    public static dz a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        dz dzVar = new dz();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        dzVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        dzVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        dzVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        dzVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 5:
                        dzVar.f = com.bytedance.android.live.base.model.user.x.a(gVar);
                        break;
                    case 6:
                        dzVar.e = ih.a(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return dzVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final dz decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
