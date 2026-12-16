package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.livesdk.gift.model.a;
import java.util.ArrayList;

/* compiled from: _GameGiftData_MonkeyGameData_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class k implements com.bytedance.android.tools.pbadapter.a.b<a.C0112a> {
    public static a.C0112a a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        a.C0112a c0112a = new a.C0112a();
        c0112a.h = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        c0112a.e = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 2:
                        c0112a.a = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 3:
                        c0112a.f = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 4:
                        c0112a.g = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 5:
                        c0112a.h.add(m.a(gVar));
                        break;
                    case 6:
                        c0112a.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 7:
                        c0112a.b = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 8:
                        c0112a.d = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return c0112a;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a.C0112a decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
