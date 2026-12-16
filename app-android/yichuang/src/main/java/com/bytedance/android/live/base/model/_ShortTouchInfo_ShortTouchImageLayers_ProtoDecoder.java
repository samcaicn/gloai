package com.bytedance.android.live.base.model;

import com.bytedance.android.live.base.model.h;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class _ShortTouchInfo_ShortTouchImageLayers_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<h.a> {
    public static h.a decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        h.a aVar = new h.a();
        aVar.f2208a = new ArrayList();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return aVar;
            }
            if (b2 == 1) {
                aVar.f2208a.add(_ShortTouchInfo_ShortTouchImageLayers_Layer_ProtoDecoder.decodeStatic(gVar));
            } else if (b2 == 2) {
                aVar.f2209b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b2 == 3) {
                aVar.f2210c = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final h.a m45decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
