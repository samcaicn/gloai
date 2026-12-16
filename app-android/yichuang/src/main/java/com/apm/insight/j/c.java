package com.apm.insight.j;

import android.os.Handler;
import android.text.TextUtils;
import com.apm.insight.g;
import com.apm.insight.l.q;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Handler handler, long j, long j2) {
        super(handler, j, j2);
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        if (g.c().b()) {
            q.a((Object) "[DeviceIdTask] did is done, stop check.");
            return;
        }
        String d = g.a().d();
        if (TextUtils.isEmpty(d) || "0".equals(d)) {
            a(c());
            str = "[DeviceIdTask] did is null, continue check.";
        } else {
            g.c().a(d);
            str = "[DeviceIdTask] did is " + d;
        }
        q.a((Object) str);
    }
}
