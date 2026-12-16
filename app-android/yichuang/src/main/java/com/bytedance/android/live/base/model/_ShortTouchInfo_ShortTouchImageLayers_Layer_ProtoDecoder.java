package com.bytedance.android.live.base.model;

import com.bytedance.android.live.base.model.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class _ShortTouchInfo_ShortTouchImageLayers_Layer_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<h.a.C0077a> {
    public static h.a.C0077a decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        h.a.C0077a c0077a = new h.a.C0077a();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 != -1) {
                switch (b2) {
                    case 1:
                        c0077a.f2211a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 2:
                        c0077a.f2212b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 3:
                        c0077a.f2213c = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 4:
                        c0077a.d = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 5:
                        c0077a.e = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 6:
                        c0077a.f = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a2);
                return c0077a;
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final h.a.C0077a m44decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
