package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LiveCoreSDKData_ResolutionParams_ProtoDecoder implements b<LiveCoreSDKData.ResolutionParams> {
    public static LiveCoreSDKData.ResolutionParams decodeStatic(g gVar) throws Exception {
        LiveCoreSDKData.ResolutionParams resolutionParams = new LiveCoreSDKData.ResolutionParams();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        resolutionParams.width = (int) h.c(gVar);
                        break;
                    case 2:
                        resolutionParams.height = (int) h.c(gVar);
                        break;
                    case 3:
                        resolutionParams.defaultBitrate = (int) h.c(gVar);
                        break;
                    case 4:
                        resolutionParams.minBitrate = (int) h.c(gVar);
                        break;
                    case 5:
                        resolutionParams.maxBitrate = (int) h.c(gVar);
                        break;
                    case 6:
                        resolutionParams.fps = (int) h.c(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return resolutionParams;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LiveCoreSDKData.ResolutionParams decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
