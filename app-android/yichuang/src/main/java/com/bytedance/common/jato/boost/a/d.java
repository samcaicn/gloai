package com.bytedance.common.jato.boost.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;

/* compiled from: MtkCpuBoost.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements c {
    private Object a;
    private Method b;
    private Method c;
    private Method d;
    private Method e;
    private a f;

    @Override // com.bytedance.common.jato.boost.a.c
    public void a(a aVar, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = aVar;
        try {
            Class forName = ZeusTransformUtils.forName("com.mediatek.perfservice.PerfServiceWrapper", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                this.a = forName.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused) {
                this.a = forName.getConstructor(Context.class).newInstance(context2);
            }
            this.b = forName.getDeclaredMethod("userRegScn", new Class[0]);
            this.c = forName.getDeclaredMethod("userRegScnConfig", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            this.d = forName.getDeclaredMethod("userEnable", Integer.TYPE);
            this.e = forName.getDeclaredMethod("userResetAll", new Class[0]);
        } catch (Throwable th) {
            this.f.b("cpuboost init fail: " + th.getMessage());
        }
    }

    @Override // com.bytedance.common.jato.boost.a.c
    public boolean a(long j) {
        return a(j, 23) || a(j, 4);
    }

    @Override // com.bytedance.common.jato.boost.a.c
    public boolean b(long j) {
        return a(j, 8);
    }

    @Override // com.bytedance.common.jato.boost.a.c
    public void a() {
        try {
            this.e.invoke(this.a, new Object[0]);
        } catch (Throwable th) {
            this.f.b("cpuboost release fail" + th.getMessage());
        }
    }

    private boolean a(long j, int i) {
        if (j <= 0) {
            return false;
        }
        try {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.b.invoke(this.a, new Object[0]), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            this.c.invoke(this.a, Integer.valueOf(intValue), Integer.valueOf(i), 1000, 0, 0, 0);
            this.d.invoke(this.a, Integer.valueOf(intValue));
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.common.jato.boost.a.d.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        d.this.e.invoke(d.this.a, new Object[0]);
                    } catch (Throwable th) {
                        d.this.f.b("cpuboost boost fail:" + th.getMessage());
                    }
                }
            }, j);
            return true;
        } catch (Throwable th) {
            this.f.b("cpuboost boost fail: " + th.getMessage());
            return false;
        }
    }
}
