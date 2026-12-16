package com.bytedance.android.livesdk.gift.model;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _DoodleTemplate_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<DoodleTemplate> {
    public static DoodleTemplate decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        DoodleTemplate doodleTemplate = new DoodleTemplate();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return doodleTemplate;
            }
            if (b == 1) {
                doodleTemplate.id = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b == 2) {
                doodleTemplate.image = com.bytedance.android.live.base.model.m.a(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final DoodleTemplate m319decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
