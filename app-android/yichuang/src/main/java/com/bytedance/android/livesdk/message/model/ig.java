package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.ea;
import java.util.ArrayList;

/* compiled from: _RoomNotifyMessageExtra_Background_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ig implements com.bytedance.android.tools.pbadapter.a.b<ea.a> {
    public static ea.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ea.a aVar = new ea.a();
        aVar.mUrls = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return aVar;
            }
            if (b == 1) {
                aVar.width = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 2) {
                aVar.height = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            } else if (b == 3) {
                aVar.mUrls.add(com.bytedance.android.tools.pbadapter.a.h.d(gVar));
            } else if (b == 4) {
                aVar.mUri = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ea.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
