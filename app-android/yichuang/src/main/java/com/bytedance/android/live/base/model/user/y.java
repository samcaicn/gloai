package com.bytedance.android.live.base.model.user;

/* compiled from: _XiguaParams_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class y implements com.bytedance.android.tools.pbadapter.a.b<XiguaParams> {
    public static XiguaParams a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        XiguaParams xiguaParams = new XiguaParams();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return xiguaParams;
            }
            if (b2 == 1) {
                xiguaParams.userAuthInfo = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                switch (b2) {
                    case 8:
                        xiguaParams.xiguaUid = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 9:
                        xiguaParams.nickName = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 10:
                        xiguaParams.avatarThumb = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 11:
                        xiguaParams.avatarMedium = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 12:
                        xiguaParams.avatarLarge = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final XiguaParams decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
