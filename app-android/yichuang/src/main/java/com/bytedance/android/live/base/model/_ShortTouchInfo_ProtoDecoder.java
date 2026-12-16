package com.bytedance.android.live.base.model;

import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class _ShortTouchInfo_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<h> {
    public static h decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        h hVar = new h();
        hVar.k = new ArrayList();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 != -1) {
                switch (b2) {
                    case 1:
                        hVar.f2205a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 2:
                        hVar.f2206b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        hVar.f2207c = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 4:
                        hVar.d = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 5:
                        hVar.e = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 6:
                        hVar.f = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 7:
                        hVar.h = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 8:
                        hVar.i = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 9:
                        hVar.j = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 10:
                        hVar.k.add(com.bytedance.android.tools.pbadapter.a.h.d(gVar));
                        break;
                    case 11:
                        hVar.g = _ShortTouchInfo_ShortTouchImageLayers_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 12:
                        hVar.l = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a2);
                return hVar;
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final h m43decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
