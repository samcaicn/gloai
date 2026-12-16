package com.bytedance.android.live.base.model;

import com.bytedance.android.live.base.model.ImageModel;

/* compiled from: _ImageModel_Content_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class l implements com.bytedance.android.tools.pbadapter.a.b<ImageModel.a> {
    public static ImageModel.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ImageModel.a aVar = new ImageModel.a();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return aVar;
            }
            if (b2 == 1) {
                aVar.f2154a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b2 == 2) {
                aVar.f2155b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b2 == 3) {
                aVar.f2156c = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ImageModel.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
