package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LinkmicInfo_ProtoDecoder implements b<LinkmicInfo> {
    public static LinkmicInfo decodeStatic(g gVar) throws Exception {
        LinkmicInfo linkmicInfo = new LinkmicInfo();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        linkmicInfo.mAccessKey = h.d(gVar);
                        break;
                    case 2:
                        linkmicInfo.mInteractId = h.c(gVar);
                        break;
                    case 3:
                        linkmicInfo.isJoinable = h.a(gVar);
                        break;
                    case 4:
                        linkmicInfo.mConfluenceType = h.b(gVar);
                        break;
                    case 5:
                        linkmicInfo.mRtcInfo = h.d(gVar);
                        break;
                    case 6:
                        linkmicInfo.mAppId = h.d(gVar);
                        break;
                    case 7:
                        linkmicInfo.mAppSign = h.d(gVar);
                        break;
                    case 8:
                        linkmicInfo.mInteractIdStr = h.d(gVar);
                        break;
                    case 9:
                        linkmicInfo.mVendor = (int) h.c(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return linkmicInfo;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LinkmicInfo decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
