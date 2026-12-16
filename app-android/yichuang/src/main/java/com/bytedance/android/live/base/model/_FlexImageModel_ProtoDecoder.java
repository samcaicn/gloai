package com.bytedance.android.live.base.model;

import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class _FlexImageModel_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<FlexImageModel> {
    public static FlexImageModel decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        FlexImageModel flexImageModel = new FlexImageModel();
        flexImageModel.mUrls = new ArrayList();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return flexImageModel;
            }
            if (b2 == 1) {
                flexImageModel.mUrls.add(com.bytedance.android.tools.pbadapter.a.h.d(gVar));
            } else if (b2 == 2) {
                flexImageModel.mUri = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final FlexImageModel m39decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
