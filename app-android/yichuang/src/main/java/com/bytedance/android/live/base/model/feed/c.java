package com.bytedance.android.live.base.model.feed;

import com.bytedance.android.live.base.model.feed.a;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* compiled from: _FeedExtra_LogPb_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class c implements com.bytedance.android.tools.pbadapter.a.b<a.C0076a> {
    public static a.C0076a a(g gVar) throws Exception {
        a.C0076a c0076a = new a.C0076a();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return c0076a;
            }
            if (b2 == 1) {
                c0076a.f2195a = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a.C0076a decode(g gVar) throws Exception {
        return a(gVar);
    }
}
