package com.bytedance.android.livesdk.message.linker;

import com.bytedance.android.live.liveinteract.multianchor.g.o;
import java.util.ArrayList;

/* compiled from: _LinkerLockPositionContent_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class j implements com.bytedance.android.tools.pbadapter.a.b<LinkerLockPositionContent> {
    public static LinkerLockPositionContent a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        LinkerLockPositionContent linkerLockPositionContent = new LinkerLockPositionContent();
        linkerLockPositionContent.lockedPositions = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return linkerLockPositionContent;
            }
            if (b == 1) {
                linkerLockPositionContent.lockedPositions.add(o.a(gVar));
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final LinkerLockPositionContent decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
