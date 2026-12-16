package com.bytedance.android.live.profit.privilege.model;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.live.profit.privilege.model.ScreenChatTabResponse;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* compiled from: _ScreenChatTabResponse_TabItem_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class e implements com.bytedance.android.tools.pbadapter.a.b<ScreenChatTabResponse.TabItem> {
    public static ScreenChatTabResponse.TabItem a(g gVar) throws Exception {
        ScreenChatTabResponse.TabItem tabItem = new ScreenChatTabResponse.TabItem();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        tabItem.status = h.b(gVar);
                        break;
                    case 2:
                        tabItem.style = h.b(gVar);
                        break;
                    case 3:
                        tabItem.diamondCount = h.c(gVar);
                        break;
                    case 4:
                        tabItem.img = m.a(gVar);
                        break;
                    case 5:
                        tabItem.landscapeImg = m.a(gVar);
                        break;
                    case 6:
                        tabItem.toast = h.d(gVar);
                        break;
                    case 7:
                        tabItem.commentToast = h.d(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return tabItem;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ScreenChatTabResponse.TabItem decode(g gVar) throws Exception {
        return a(gVar);
    }
}
