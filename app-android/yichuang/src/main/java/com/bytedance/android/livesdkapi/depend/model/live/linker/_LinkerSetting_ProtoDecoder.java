package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkerSetting_ProtoDecoder implements b<LinkerSetting> {
    public static LinkerSetting decodeStatic(g gVar) throws Exception {
        LinkerSetting linkerSetting = new LinkerSetting();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        linkerSetting.maxLimit = h.c(gVar);
                        break;
                    case 2:
                        linkerSetting.linkType = (int) h.c(gVar);
                        break;
                    case 3:
                        linkerSetting.scene = (int) h.c(gVar);
                        break;
                    case 4:
                        linkerSetting.ownerUserId = h.d(gVar);
                        break;
                    case 5:
                        linkerSetting.ownerRoomId = h.c(gVar);
                        break;
                    case 6:
                        linkerSetting.vendor = (int) h.c(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return linkerSetting;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkerSetting decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
