package com.bytedance.android.livesdkapi.depend.model;

import com.bytedance.android.live.base.model._ShortTouchArea_ProtoDecoder;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _ShortTouchResponseData_ProtoDecoder implements b<ShortTouchResponseData> {
    public static ShortTouchResponseData decodeStatic(g gVar) throws Exception {
        ShortTouchResponseData shortTouchResponseData = new ShortTouchResponseData();
        shortTouchResponseData.shortTouchAreas = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return shortTouchResponseData;
            }
            if (b == 1) {
                shortTouchResponseData.shortTouchAreas.add(_ShortTouchArea_ProtoDecoder.decodeStatic(gVar));
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final ShortTouchResponseData decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
