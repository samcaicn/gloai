package com.bytedance.android.live.base.model;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class _ShortTouchArea_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<f> {
    public static f decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        f fVar = new f();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 != -1) {
                switch (b2) {
                    case 1:
                        fVar.f2186a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 2:
                        fVar.f2187b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 3:
                        fVar.f2188c = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        fVar.d = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 5:
                        fVar.f = _ShortTouchInfo_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 6:
                        fVar.g = _ShortTouchBigCard_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 7:
                        fVar.h = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 8:
                        fVar.i = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a2);
                return fVar;
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final f m41decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
