package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.ce;
import java.util.ArrayList;

/* compiled from: _LinkOChannelMessage_LinkOChannelHostModifyContent_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ha implements com.bytedance.android.tools.pbadapter.a.b<ce.a> {
    public static ce.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ce.a aVar = new ce.a();
        aVar.a = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return aVar;
            }
            if (b == 1) {
                aVar.a.add(com.bytedance.android.tools.pbadapter.a.h.d(gVar));
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ce.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
