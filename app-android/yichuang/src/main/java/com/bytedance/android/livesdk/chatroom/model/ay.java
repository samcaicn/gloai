package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdkapi.message._Text_ProtoDecoder;

/* compiled from: _LuckyBoxTextMessageParams_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ay implements com.bytedance.android.tools.pbadapter.a.b<af> {
    public static af a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        af afVar = new af();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return afVar;
            }
            if (b == 1) {
                afVar.a = _Text_ProtoDecoder.decodeStatic(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final af decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
