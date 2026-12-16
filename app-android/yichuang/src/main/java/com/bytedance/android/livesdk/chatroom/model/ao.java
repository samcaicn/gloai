package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.chatroom.model.i;
import com.bytedance.android.livesdkapi.depend.model.live._BannerInRoom_ProtoDecoder;
import java.util.ArrayList;

/* compiled from: _BannerInRoomCollection_BannerInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ao implements com.bytedance.android.tools.pbadapter.a.b<i.a> {
    public static i.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        i.a aVar = new i.a();
        aVar.c = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        aVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 2:
                        aVar.c.add(_BannerInRoom_ProtoDecoder.decodeStatic(gVar));
                        break;
                    case 3:
                        aVar.d = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 4:
                        aVar.e = an.a(gVar);
                        break;
                    case 5:
                        aVar.f = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        aVar.g = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        aVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 8:
                        aVar.h = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return aVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final i.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
