package com.bytedance.android.live.profit.privilege.model;

import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* compiled from: _ScreenChatTabResponse_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class d implements com.bytedance.android.tools.pbadapter.a.b<ScreenChatTabResponse> {
    public static ScreenChatTabResponse a(g gVar) throws Exception {
        ScreenChatTabResponse screenChatTabResponse = new ScreenChatTabResponse();
        screenChatTabResponse.item = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return screenChatTabResponse;
            }
            if (b == 1) {
                screenChatTabResponse.item.add(e.a(gVar));
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ScreenChatTabResponse decode(g gVar) throws Exception {
        return a(gVar);
    }
}
