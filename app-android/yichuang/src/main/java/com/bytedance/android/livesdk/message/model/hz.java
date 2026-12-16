package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.Cdo;

/* compiled from: _RedPacket_UserInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hz implements com.bytedance.android.tools.pbadapter.a.b<Cdo.a> {
    public static Cdo.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        Cdo.a aVar = new Cdo.a();
        long a = gVar.a();
        while (gVar.b() != -1) {
            com.bytedance.android.tools.pbadapter.a.h.f(gVar);
        }
        gVar.a(a);
        aVar.a();
        return aVar;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Cdo.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
