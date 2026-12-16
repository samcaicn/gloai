package com.bytedance.android.live.base.model.follow;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* compiled from: _ScheduledLiveItem_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b implements com.bytedance.android.tools.pbadapter.a.b<ScheduledLiveItem> {
    public static ScheduledLiveItem a(g gVar) throws Exception {
        ScheduledLiveItem scheduledLiveItem = new ScheduledLiveItem();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return scheduledLiveItem;
            }
            if (b2 == 1) {
                scheduledLiveItem.userId = h.d(gVar);
            } else if (b2 == 2) {
                scheduledLiveItem.unionId = h.d(gVar);
            } else if (b2 == 3) {
                scheduledLiveItem.avatar = m.a(gVar);
            } else if (b2 == 4) {
                scheduledLiveItem.nickName = h.d(gVar);
            } else if (b2 == 5) {
                scheduledLiveItem.scheduledText = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ScheduledLiveItem decode(g gVar) throws Exception {
        return a(gVar);
    }
}
