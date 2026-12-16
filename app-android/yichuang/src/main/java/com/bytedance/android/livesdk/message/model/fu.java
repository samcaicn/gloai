package com.bytedance.android.livesdk.message.model;

/* compiled from: _GamePromoteInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fu implements com.bytedance.android.tools.pbadapter.a.b<GamePromoteInfo> {
    public static GamePromoteInfo a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        GamePromoteInfo gamePromoteInfo = new GamePromoteInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return gamePromoteInfo;
            }
            if (b == 1) {
                gamePromoteInfo.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final GamePromoteInfo decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
