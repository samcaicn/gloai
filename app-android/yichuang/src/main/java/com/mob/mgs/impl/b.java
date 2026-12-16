package com.mob.mgs.impl;

import com.mob.MobSDK;
import com.mob.commons.CSCenter;
import com.mob.tools.utils.DH;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    public static void a() {
        if (CSCenter.getInstance().isAppListDataEnable()) {
            new h() { // from class: com.mob.mgs.impl.b.1
                @Override // com.mob.tools.utils.j
                public void a() {
                    boolean isInMainProcess = DH.SyncMtd.isInMainProcess();
                    e.a().a("mgs init, main p: " + isInMainProcess);
                    if (isInMainProcess && !MobSDK.isForb()) {
                        f.a().b();
                        c.a().b();
                    }
                }
            }.start();
        }
    }

    public static boolean b() {
        Boolean c = c();
        if (c == null) {
            c = Boolean.TRUE;
        }
        return c.booleanValue();
    }

    private static Boolean c() {
        Boolean a = i.a();
        Boolean b = i.b();
        if (a != null && (b == null || a != b)) {
            a(a.booleanValue(), false);
        }
        return a;
    }

    public static void a(final boolean z, final boolean z2) {
        new h() { // from class: com.mob.mgs.impl.b.2
            @Override // com.mob.tools.utils.j
            public void a() {
                d.a(z, z2);
                i.b(z);
                String f2 = f.a().f();
                String a = com.mob.mcl.b.a.a();
                e.a().a("[setDS] save buff DId: " + f2 + ", GId: " + a);
                i.a(f2);
                i.b(a);
            }
        }.start();
    }

    public static void a(final boolean z) {
        new h() { // from class: com.mob.mgs.impl.b.3
            @Override // com.mob.tools.utils.j
            public void a() {
                Boolean b = i.b();
                if (b == null) {
                    b.a(z, false);
                    return;
                }
                String f2 = f.a().f();
                String c = i.c();
                String a = com.mob.mcl.b.a.a();
                String d = i.d();
                e.a().a("[setDS] currDId: " + f2 + ", buffDId: " + c);
                e.a().a("[setDS] currGId: " + a + ", buffGId: " + d);
                if (!c.equals(f2) || !d.equals(a)) {
                    b.a(z, true);
                }
                if (z != b.booleanValue()) {
                    b.a(z, false);
                }
            }
        }.start();
        i.a(z);
    }
}
