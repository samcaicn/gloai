package com.bytedance.android.livesdk.chatroom.model;

/* compiled from: _BannerInRoomCollection_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ap implements com.bytedance.android.tools.pbadapter.a.b<i> {
    public static i a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        i iVar = new i();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        iVar.b = ao.a(gVar);
                        break;
                    case 2:
                        iVar.a = ao.a(gVar);
                        break;
                    case 3:
                        iVar.c = ao.a(gVar);
                        break;
                    case 4:
                        iVar.d = ao.a(gVar);
                        break;
                    case 5:
                        iVar.e = ao.a(gVar);
                        break;
                    case 6:
                        iVar.f = ao.a(gVar);
                        break;
                    case 7:
                        iVar.g = ao.a(gVar);
                        break;
                    case 8:
                        iVar.h = ao.a(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return iVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final i decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
