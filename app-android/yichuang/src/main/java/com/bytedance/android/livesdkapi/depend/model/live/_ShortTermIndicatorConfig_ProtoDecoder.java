package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _ShortTermIndicatorConfig_ProtoDecoder implements b<ShortTermIndicatorConfig> {
    public static ShortTermIndicatorConfig decodeStatic(g gVar) throws Exception {
        ShortTermIndicatorConfig shortTermIndicatorConfig = new ShortTermIndicatorConfig();
        shortTermIndicatorConfig.elements = new HashMap();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return shortTermIndicatorConfig;
            }
            if (b == 1) {
                long a2 = gVar.a();
                Integer num = null;
                ShortTermIndicatorConfig.Element element = null;
                while (true) {
                    int b2 = gVar.b();
                    if (b2 == -1) {
                        break;
                    }
                    if (b2 == 1) {
                        num = Integer.valueOf(h.b(gVar));
                    } else if (b2 == 2) {
                        element = _ShortTermIndicatorConfig_Element_ProtoDecoder.decodeStatic(gVar);
                    }
                }
                gVar.a(a2);
                if (num == null) {
                    throw new IllegalStateException("Map key must not be null!");
                }
                if (element == null) {
                    throw new IllegalStateException("Map value must not be null!");
                }
                shortTermIndicatorConfig.elements.put(num, element);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final ShortTermIndicatorConfig decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
