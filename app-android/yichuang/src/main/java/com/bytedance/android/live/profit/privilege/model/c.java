package com.bytedance.android.live.profit.privilege.model;

import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* compiled from: _ScreenChatSendResponse_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class c implements com.bytedance.android.tools.pbadapter.a.b<ScreenChatSendResponse> {
    public static ScreenChatSendResponse a(g gVar) throws Exception {
        ScreenChatSendResponse screenChatSendResponse = new ScreenChatSendResponse();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return screenChatSendResponse;
            }
            if (b == 1) {
                screenChatSendResponse.orderId = h.d(gVar);
            } else if (b == 2) {
                screenChatSendResponse.leftDiamond = Long.valueOf(h.c(gVar));
            } else if (b == 3) {
                screenChatSendResponse.msgId = h.c(gVar);
            } else if (b == 4) {
                screenChatSendResponse.toast = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ScreenChatSendResponse decode(g gVar) throws Exception {
        return a(gVar);
    }
}
