package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model._ShortTouchArea_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _ShortTouchAreaMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class io implements com.bytedance.android.tools.pbadapter.a.b<eh> {
    public static eh a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        eh ehVar = new eh();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return ehVar;
            }
            if (b == 1) {
                ehVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                ehVar.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 3) {
                ehVar.b = _ShortTouchArea_ProtoDecoder.decodeStatic(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final eh decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
