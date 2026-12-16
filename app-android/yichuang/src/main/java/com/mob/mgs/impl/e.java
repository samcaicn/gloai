package com.mob.mgs.impl;

import com.mob.tools.MobLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class e {
    private static e a = new e();

    private e() {
    }

    public static e a() {
        return a;
    }

    public void b(String str) {
        MobLog.getInstance().d("[MC][MGS]" + str, new Object[0]);
    }

    public void a(String str) {
        MobLog.getInstance().d("[MC][MGS]" + str, new Object[0]);
    }

    public void b(Throwable th) {
        MobLog.getInstance().e(th, "[MC][MGS]", new Object[0]);
    }

    public void a(Throwable th) {
        MobLog.getInstance().d(th, "[MC][MGS]", new Object[0]);
    }

    public void a(String str, Throwable th) {
        MobLog.getInstance().d(th, "[MC][MGS] " + str, new Object[0]);
    }
}
