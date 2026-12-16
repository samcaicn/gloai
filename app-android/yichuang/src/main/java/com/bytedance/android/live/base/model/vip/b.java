package com.bytedance.android.live.base.model.vip;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.HashMap;

/* compiled from: _VipBadge_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b implements com.bytedance.android.tools.pbadapter.a.b<VipBadge> {
    public static VipBadge a(g gVar) throws Exception {
        VipBadge vipBadge = new VipBadge();
        vipBadge.icons = new HashMap();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return vipBadge;
            }
            if (b2 == 1) {
                long a3 = gVar.a();
                Long l = null;
                ImageModel imageModel = null;
                while (true) {
                    int b3 = gVar.b();
                    if (b3 == -1) {
                        break;
                    }
                    if (b3 == 1) {
                        l = Long.valueOf(h.c(gVar));
                    } else if (b3 == 2) {
                        imageModel = m.a(gVar);
                    }
                }
                gVar.a(a3);
                if (l == null) {
                    throw new IllegalStateException("Map key must not be null!");
                }
                if (imageModel == null) {
                    throw new IllegalStateException("Map value must not be null!");
                }
                vipBadge.icons.put(l, imageModel);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final VipBadge decode(g gVar) throws Exception {
        return a(gVar);
    }
}
