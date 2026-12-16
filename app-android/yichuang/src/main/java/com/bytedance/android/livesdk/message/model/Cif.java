package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _RoomMessage_ProtoDecoder.java */
/* renamed from: com.bytedance.android.livesdk.message.model.if, reason: invalid class name */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class Cif implements com.bytedance.android.tools.pbadapter.a.b<dy> {
    public static dy a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        dy dyVar = new dy();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return dyVar;
            }
            if (b == 1) {
                dyVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                dyVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b == 3) {
                dyVar.b = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final dy decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
