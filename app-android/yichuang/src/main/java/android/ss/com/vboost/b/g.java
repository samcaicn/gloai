package android.ss.com.vboost.b;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;

/* compiled from: MTKPerfService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f68a = false;

    /* renamed from: b, reason: collision with root package name */
    private static Class<?> f69b;

    /* renamed from: c, reason: collision with root package name */
    private static Method f70c;
    private static Method d;
    private static Method e;
    private static Method f;
    private static Method g;
    private static Method h;
    private static Method i;
    private Object j;

    private void c() {
        synchronized (g.class) {
            if (!f68a) {
                try {
                    android.ss.com.vboost.e.c.a("MTKPerfService", "reflect com.mediatek.perfservice.PerfServiceWrapper class.");
                    f69b = android.ss.com.vboost.e.b.a("com.mediatek.perfservice.PerfServiceWrapper");
                    android.ss.com.vboost.e.c.a("MTKPerfService", "reflect userGetCapability method.");
                    d = android.ss.com.vboost.e.b.a(f69b, "userGetCapability", Integer.TYPE);
                    android.ss.com.vboost.e.c.a("MTKPerfService", "reflect userRegScn method.");
                    e = android.ss.com.vboost.e.b.a(f69b, "userRegScn", new Class[0]);
                    android.ss.com.vboost.e.c.a("MTKPerfService", "reflect userRegScnConfig method.");
                    f = android.ss.com.vboost.e.b.a(f69b, "userRegScnConfig", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
                    android.ss.com.vboost.e.c.a("MTKPerfService", "reflect userEnable method.");
                    g = android.ss.com.vboost.e.b.a(f69b, "userEnable", Integer.TYPE);
                    android.ss.com.vboost.e.c.a("MTKPerfService", "reflect userEnableTimeoutMs method.");
                    h = android.ss.com.vboost.e.b.a(f69b, "userEnableTimeoutMs", Integer.TYPE, Integer.TYPE);
                    android.ss.com.vboost.e.c.a("MTKPerfService", "reflect userDisable method.");
                    i = android.ss.com.vboost.e.b.a(f69b, "userDisable", Integer.TYPE);
                    f68a = true;
                    android.ss.com.vboost.e.c.b("MTKPerfService", "MTKPerfService is loaded.");
                } catch (Exception e2) {
                    f68a = false;
                    android.ss.com.vboost.e.c.d("MTKPerfService", "PerfService() : Exception_1 = " + e2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return f68a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.j = null;
        c();
        try {
            Class<?> cls = f69b;
            if (cls != null) {
                this.j = android.ss.com.vboost.e.b.a(cls, Context.class).newInstance(context2);
            }
        } catch (Exception e2) {
            try {
                this.j = android.ss.com.vboost.e.b.a(f69b, new Class[0]).newInstance(new Object[0]);
            } catch (Exception unused) {
                android.ss.com.vboost.e.c.d("MTKPerfService", "MTKPerfService() : Exception_4 = " + e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i2) {
        try {
            Method method = d;
            if (method != null) {
                return ((Integer) ZeusTransformUtils.preCheckCast(method.invoke(this.j, Integer.valueOf(i2)), Integer.class, "com.byted.broadcast.lite")).intValue();
            }
            return -1;
        } catch (Exception e2) {
            android.ss.com.vboost.e.c.d("MTKPerfService", "Exception " + e2);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        try {
            Method method = e;
            if (method != null) {
                return ((Integer) ZeusTransformUtils.preCheckCast(method.invoke(this.j, new Object[0]), Integer.class, "com.byted.broadcast.lite")).intValue();
            }
            return -1;
        } catch (Exception e2) {
            android.ss.com.vboost.e.c.d("MTKPerfService", "Exception " + e2);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i2, int i3, int i4, int i5, int i6, int i7) {
        try {
            Method method = f;
            if (method != null) {
                method.invoke(this.j, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7));
                android.ss.com.vboost.e.c.b("MTKPerfService", "invoke userRegScnConfig with handle " + i2 + " and cmd " + i3);
            }
        } catch (Exception e2) {
            android.ss.com.vboost.e.c.d("MTKPerfService", "Exception " + e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i2, int i3) {
        try {
            Method method = h;
            if (method != null) {
                method.invoke(this.j, Integer.valueOf(i2), Integer.valueOf(i3));
                android.ss.com.vboost.e.c.b("MTKPerfService", "invoke userEnableTimeoutMs with handle " + i2 + " and timeout " + i3);
            }
        } catch (Exception e2) {
            android.ss.com.vboost.e.c.d("MTKPerfService", "Exception " + e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i2) {
        try {
            Method method = i;
            if (method != null) {
                method.invoke(this.j, Integer.valueOf(i2));
                android.ss.com.vboost.e.c.b("MTKPerfService", "invoke userDisable with handle " + i2);
            }
        } catch (Exception e2) {
            android.ss.com.vboost.e.c.d("MTKPerfService", "Exception " + e2);
        }
    }
}
