package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LiveCoreSDKData_ProtoDecoder implements b<LiveCoreSDKData> {
    public static LiveCoreSDKData decodeStatic(g gVar) throws Exception {
        LiveCoreSDKData liveCoreSDKData = new LiveCoreSDKData();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return liveCoreSDKData;
            }
            if (b == 1) {
                liveCoreSDKData.pullData = _LiveCoreSDKData_PullData_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                liveCoreSDKData.pushData = _LiveCoreSDKData_PushData_ProtoDecoder.decodeStatic(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LiveCoreSDKData decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
