package com.bytedance.android.live.base.model.user;

/* compiled from: _FansClubData_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class p implements com.bytedance.android.tools.pbadapter.a.b<FansClubData> {
    public static FansClubData a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        FansClubData fansClubData = new FansClubData();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 != -1) {
                switch (b2) {
                    case 1:
                        fansClubData.clubName = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 2:
                        fansClubData.level = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 3:
                        fansClubData.userFansClubStatus = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 4:
                        fansClubData.badge = q.a(gVar);
                        break;
                    case 5:
                        fansClubData.anchorId = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 6:
                        fansClubData.unionId = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a2);
                return fansClubData;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final FansClubData decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
