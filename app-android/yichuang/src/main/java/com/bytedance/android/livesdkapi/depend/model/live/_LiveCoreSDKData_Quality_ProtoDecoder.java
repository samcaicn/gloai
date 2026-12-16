package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LiveCoreSDKData_Quality_ProtoDecoder implements b<LiveCoreSDKData.Quality> {
    public static LiveCoreSDKData.Quality decodeStatic(g gVar) throws Exception {
        LiveCoreSDKData.Quality quality = new LiveCoreSDKData.Quality();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return quality;
            }
            if (b == 1) {
                quality.name = h.d(gVar);
            } else if (b == 2) {
                quality.sdkKey = h.d(gVar);
            } else if (b == 3) {
                quality.encodeFormat = h.d(gVar);
            } else if (b == 4) {
                quality.resolution = h.d(gVar);
            } else if (b == 5) {
                quality.level = h.b(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LiveCoreSDKData.Quality decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
