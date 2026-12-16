package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.au;

/* compiled from: _GameInviteMessage_InvitationSwitch_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class fr implements com.bytedance.android.tools.pbadapter.a.b<au.b> {
    public static au.b a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        au.b bVar = new au.b();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        bVar.a = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 2:
                        bVar.b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 3:
                        bVar.c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        bVar.d = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        bVar.e = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        bVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 7:
                        bVar.g = fs.a(gVar);
                        break;
                    case 8:
                        bVar.h = ft.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        bVar.i = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return bVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final au.b decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
