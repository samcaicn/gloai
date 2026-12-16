package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _LiveCoreSDKData_Options_ProtoDecoder implements b<LiveCoreSDKData.Options> {
    public static LiveCoreSDKData.Options decodeStatic(g gVar) throws Exception {
        LiveCoreSDKData.Options options = new LiveCoreSDKData.Options();
        options.qualityList = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return options;
            }
            if (b == 1) {
                options.defaultQuality = _LiveCoreSDKData_Quality_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 2) {
                options.qualityList.add(_LiveCoreSDKData_Quality_ProtoDecoder.decodeStatic(gVar));
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final LiveCoreSDKData.Options decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
