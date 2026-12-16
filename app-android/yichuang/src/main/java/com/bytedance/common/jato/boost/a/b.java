package com.bytedance.common.jato.boost.a;

import android.content.Context;
import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;

/* compiled from: HisiCpuBoost.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements c {
    private Class a = null;
    private Method b = null;
    private Object c = null;
    private a d;

    @Override // com.bytedance.common.jato.boost.a.c
    public void a() {
    }

    @Override // com.bytedance.common.jato.boost.a.c
    public boolean b(long j) {
        return false;
    }

    @Override // com.bytedance.common.jato.boost.a.c
    public void a(a aVar, Context context) {
        this.d = aVar;
        try {
            if (Build.VERSION.SDK_INT == 29) {
                Class<?> a = com.bytedance.common.jato.b.c.a("android.scrollerboostmanager.ScrollerBoostManager");
                this.c = com.bytedance.common.jato.b.c.a(a, "getInstance", (Class[]) null).invoke(a, (Object[]) null);
                this.b = com.bytedance.common.jato.b.c.a(a, "listFling", Integer.TYPE);
                a.getDeclaredMethod("init", (Class[]) null).invoke(this.c, (Object[]) null);
            } else {
                if ((Build.VERSION.SDK_INT == 28) | (Build.VERSION.SDK_INT == 27) | (Build.VERSION.SDK_INT == 26)) {
                    Class<?> a2 = com.bytedance.common.jato.b.c.a("android.iawareperf.UniPerf");
                    this.a = a2;
                    this.b = com.bytedance.common.jato.b.c.a(a2, "uniPerfEvent", Integer.TYPE, String.class, int[].class);
                    this.c = com.bytedance.common.jato.b.c.a(this.a, "getInstance", new Class[0]).invoke(null, new Object[0]);
                }
            }
        } catch (Throwable th) {
            this.d.b("cpuboost init fail:" + th);
        }
    }

    @Override // com.bytedance.common.jato.boost.a.c
    public boolean a(long j) {
        if (j <= 0) {
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT == 29) {
                this.b.invoke(this.c, Integer.valueOf((int) j));
            } else {
                if ((Build.VERSION.SDK_INT == 28) | (Build.VERSION.SDK_INT == 27) | (Build.VERSION.SDK_INT == 26)) {
                    ((Integer) ZeusTransformUtils.preCheckCast(this.b.invoke(this.c, 4099, "canBoost=true|screenOn=1", new int[0]), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                }
            }
            return true;
        } catch (Throwable th) {
            this.d.b("cpuboost boost fail:" + th);
            return false;
        }
    }
}
