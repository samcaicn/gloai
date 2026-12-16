package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LiveCoreSDKData_PushData_ProtoDecoder implements b<LiveCoreSDKData.PushData> {
    public static LiveCoreSDKData.PushData decodeStatic(g gVar) throws Exception {
        LiveCoreSDKData.PushData pushData = new LiveCoreSDKData.PushData();
        pushData.resolutionParams = new HashMap();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return pushData;
            }
            if (b == 1) {
                long a2 = gVar.a();
                String str = null;
                LiveCoreSDKData.ResolutionParams resolutionParams = null;
                while (true) {
                    int b2 = gVar.b();
                    if (b2 == -1) {
                        break;
                    }
                    if (b2 == 1) {
                        str = h.d(gVar);
                    } else if (b2 == 2) {
                        resolutionParams = _LiveCoreSDKData_ResolutionParams_ProtoDecoder.decodeStatic(gVar);
                    }
                }
                gVar.a(a2);
                if (str == null) {
                    throw new IllegalStateException("Map key must not be null!");
                }
                if (resolutionParams == null) {
                    throw new IllegalStateException("Map value must not be null!");
                }
                pushData.resolutionParams.put(str, resolutionParams);
            } else if (b == 2) {
                pushData.pushStreamLevel = h.b(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LiveCoreSDKData.PushData decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
