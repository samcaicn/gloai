package com.mob.apc.a_;

import com.mob.tools.MobLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f {
    private static f a = new f();

    private f() {
    }

    public static f a() {
        return a;
    }

    public void b(String str, Object... objArr) {
        MobLog.getInstance().i("[MC][APC]" + String.format(str, objArr));
    }

    public void a(Throwable th) {
        MobLog.getInstance().d(th, "%s", "[MC][APC]");
    }

    public void a(String str, Object... objArr) {
        MobLog.getInstance().d("[MC][APC]" + String.format(str, objArr), new Object[0]);
    }
}
