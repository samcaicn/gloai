package com.ss.android.b.a;

import com.ss.android.b.c;
import com.ss.android.b.c.b;

/* compiled from: BlackRoomHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private long a;

    public synchronized void a(com.ss.android.b.b.a aVar) {
        if (aVar == null) {
            return;
        }
        if (aVar.b()) {
            c.b("BlackRoomHelper", "lock " + aVar.d() + " " + aVar.c() + " time for " + (a(aVar.c()) / 60000) + " min");
            b.a(1, aVar);
        }
    }

    private long a(int i) {
        long j = this.a;
        if (i > 5) {
            i = 5;
        }
        if (i == 1) {
            return 60000L;
        }
        return ((long) Math.pow(j, i - 1)) * 60 * 1000;
    }
}
