package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _BannerInRoom_ProtoDecoder implements b<BannerInRoom> {
    public static BannerInRoom decodeStatic(g gVar) throws Exception {
        BannerInRoom bannerInRoom = new BannerInRoom();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        bannerInRoom.id = h.c(gVar);
                        break;
                    case 2:
                        bannerInRoom.title = h.d(gVar);
                        break;
                    case 3:
                        bannerInRoom.image = m.a(gVar);
                        break;
                    case 4:
                        bannerInRoom.height = (int) h.c(gVar);
                        break;
                    case 5:
                        bannerInRoom.width = (int) h.c(gVar);
                        break;
                    case 6:
                        bannerInRoom.schemaUrl = h.d(gVar);
                        break;
                    case 7:
                        bannerInRoom.actionType = (int) h.c(gVar);
                        break;
                    case 8:
                    default:
                        h.f(gVar);
                        break;
                    case 9:
                        bannerInRoom.priority = (int) h.c(gVar);
                        break;
                    case 10:
                        bannerInRoom.text = h.d(gVar);
                        break;
                    case 11:
                        bannerInRoom.frameType = (int) h.c(gVar);
                        break;
                    case 12:
                        bannerInRoom.extra = h.d(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return bannerInRoom;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final BannerInRoom decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
