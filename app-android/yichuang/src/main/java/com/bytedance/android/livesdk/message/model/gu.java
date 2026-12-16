package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.message.model.bz;
import java.util.ArrayList;

/* compiled from: _LinkMicGuideMessage_AnchorGuideInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gu implements com.bytedance.android.tools.pbadapter.a.b<bz.a> {
    public static bz.a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        bz.a aVar = new bz.a();
        aVar.a = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return aVar;
            }
            if (b == 1) {
                aVar.a.add(gt.a(gVar));
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bz.a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
