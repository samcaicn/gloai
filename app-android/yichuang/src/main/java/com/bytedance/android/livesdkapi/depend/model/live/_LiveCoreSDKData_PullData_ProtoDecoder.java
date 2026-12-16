package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LiveCoreSDKData_PullData_ProtoDecoder implements b<LiveCoreSDKData.PullData> {
    public static LiveCoreSDKData.PullData decodeStatic(g gVar) throws Exception {
        LiveCoreSDKData.PullData pullData = new LiveCoreSDKData.PullData();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return pullData;
            }
            if (b == 1) {
                pullData.streamData = h.d(gVar);
            } else if (b == 2) {
                pullData.options = _LiveCoreSDKData_Options_ProtoDecoder.decodeStatic(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LiveCoreSDKData.PullData decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
