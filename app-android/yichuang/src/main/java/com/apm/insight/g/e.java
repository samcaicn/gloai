package com.apm.insight.g;

import com.apm.insight.g;
import com.apm.insight.l.r;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e {
    public static boolean a(long j) {
        if (r.a(2)) {
            return true;
        }
        if (r.a(1024)) {
            return false;
        }
        return (com.apm.insight.runtime.a.b.c() == -1 || j - com.apm.insight.runtime.a.b.c() <= g.i().getLaunchCrashInterval()) && !(g.m() && g.p() == 0);
    }
}
