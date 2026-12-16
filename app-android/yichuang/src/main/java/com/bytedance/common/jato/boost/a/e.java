package com.bytedance.common.jato.boost.a;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: QcmCpuBoost.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e implements c {
    private static int[] b = {1082146816, 4095, 1082147072, 4095, 1082130432, 4095, 1082130688, 4095, 1077936128, 1};
    private static int[] c = {1115701248, 1, 1115734016, 2000};
    private static int[] d = {1077936128, 1};
    private static int[] e = {1119944704, 1};
    private static Object f = null;
    private static Method g = null;
    private static Method h = null;
    private static CopyOnWriteArrayList<Integer> j = new CopyOnWriteArrayList<>();
    private a i = null;
    Method[] a = null;

    @Override // com.bytedance.common.jato.boost.a.c
    public void a(a aVar, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i = aVar;
        try {
            Class<?> a = com.bytedance.common.jato.b.c.a("android.util.BoostFramework");
            this.a = a.getDeclaredMethods();
            try {
                f = com.bytedance.common.jato.b.c.a(a, Context.class).newInstance(context2);
            } catch (Throwable unused) {
                f = com.bytedance.common.jato.b.c.a(a, new Class[0]).newInstance(new Object[0]);
            }
            g = com.bytedance.common.jato.b.c.a(a, "perfLockAcquire", Integer.TYPE, int[].class);
            h = com.bytedance.common.jato.b.c.a(a, "perfLockReleaseHandler", Integer.TYPE);
        } catch (Throwable th) {
            this.i.b("cpuboost init fail: " + th.getMessage());
        }
    }

    @Override // com.bytedance.common.jato.boost.a.c
    public boolean a(long j2) {
        a(j2, d);
        return a(j2, b);
    }

    @Override // com.bytedance.common.jato.boost.a.c
    public boolean b(long j2) {
        return a(j2, c);
    }

    @Override // com.bytedance.common.jato.boost.a.c
    public void a() {
        if (h == null || f == null) {
            return;
        }
        for (int i = 0; i < j.size(); i++) {
            try {
                h.invoke(f, j.get(i));
            } catch (Throwable th) {
                this.i.b("cpuboost release fail" + th.getMessage());
                return;
            }
        }
    }

    private boolean a(long j2, int[] iArr) {
        int intValue;
        if (j2 <= 0) {
            return false;
        }
        try {
            if (f != null && g != null && (intValue = ((Integer) ZeusTransformUtils.preCheckCast(g.invoke(f, Integer.valueOf((int) j2), iArr), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()) != 0) {
                j.add(Integer.valueOf(intValue));
            }
            return true;
        } catch (Throwable th) {
            this.i.b("cpuboost boost fail:" + th.getMessage());
            return false;
        }
    }
}
