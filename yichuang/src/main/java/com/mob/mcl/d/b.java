package com.mob.mcl.d;

import com.mob.tools.MobLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    private static b a = new b();

    private b() {
    }

    public static b a() {
        return a;
    }

    public void b(String str) {
        MobLog.getInstance().d("[MC][MCL]" + str, new Object[0]);
    }

    public void a(String str) {
        MobLog.getInstance().d("[MC][MCL]" + str, new Object[0]);
    }

    public void a(Throwable th) {
        MobLog.getInstance().d(th, "%s", "[MC][MCL]");
    }

    public void a(String str, Throwable th) {
        MobLog.getInstance().d(th, "%s", "[MC][MCL] " + str);
    }
}
