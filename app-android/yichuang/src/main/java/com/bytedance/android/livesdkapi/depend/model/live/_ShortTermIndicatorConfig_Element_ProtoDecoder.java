package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _ShortTermIndicatorConfig_Element_ProtoDecoder implements b<ShortTermIndicatorConfig.Element> {
    public static ShortTermIndicatorConfig.Element decodeStatic(g gVar) throws Exception {
        ShortTermIndicatorConfig.Element element = new ShortTermIndicatorConfig.Element();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return element;
            }
            if (b == 1) {
                element.type = h.b(gVar);
            } else if (b == 2) {
                element.priority = h.b(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final ShortTermIndicatorConfig.Element decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
