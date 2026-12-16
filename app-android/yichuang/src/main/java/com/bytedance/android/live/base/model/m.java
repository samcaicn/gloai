package com.bytedance.android.live.base.model;

import java.util.ArrayList;

/* compiled from: _ImageModel_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class m implements com.bytedance.android.tools.pbadapter.a.b<ImageModel> {
    public static ImageModel a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ImageModel imageModel = new ImageModel();
        imageModel.mUrls = new ArrayList();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 != -1) {
                switch (b2) {
                    case 1:
                        imageModel.mUrls.add(com.bytedance.android.tools.pbadapter.a.h.d(gVar));
                        break;
                    case 2:
                        imageModel.mUri = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        imageModel.height = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        imageModel.width = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        imageModel.avgColor = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 6:
                        imageModel.imageType = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 7:
                        imageModel.schema = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 8:
                        imageModel.content = l.a(gVar);
                        break;
                    case 9:
                        imageModel.isAnimated = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a2);
                return imageModel;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ImageModel decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
