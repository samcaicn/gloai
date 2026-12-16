package com.bytedance.android.live.base.model;

import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class _FlexImageStruct_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<FlexImageStruct> {
    public static FlexImageStruct decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        FlexImageStruct flexImageStruct = new FlexImageStruct();
        flexImageStruct.flexSetting = new ArrayList();
        flexImageStruct.urlList = new ArrayList();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return flexImageStruct;
            }
            if (b2 == 1) {
                flexImageStruct.urlList.add(com.bytedance.android.tools.pbadapter.a.h.d(gVar));
            } else if (b2 == 2) {
                flexImageStruct.uri = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else if (b2 == 3) {
                flexImageStruct.flexSetting.add(Long.valueOf(com.bytedance.android.tools.pbadapter.a.h.c(gVar)));
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final FlexImageStruct m40decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
