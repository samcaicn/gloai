package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model._FlexImageStruct_ProtoDecoder;
import com.bytedance.android.livesdk.message.model.eo;
import com.bytedance.android.livesdkapi.message._Text_ProtoDecoder;

/* compiled from: _ToolbarItemMessage_BubbleConfig_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class iy implements com.bytedance.android.tools.pbadapter.a.b<eo.a> {
    public static eo.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        eo.a aVar = new eo.a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        aVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 2:
                        aVar.e = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        aVar.c = _Text_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 4:
                        aVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 5:
                        aVar.f = _FlexImageStruct_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 6:
                        aVar.g = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return aVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final eo.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
