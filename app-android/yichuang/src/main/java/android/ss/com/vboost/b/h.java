package android.ss.com.vboost.b;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import java.util.Arrays;

/* compiled from: QcomBoostFramework.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f71a = false;

    /* renamed from: b, reason: collision with root package name */
    private static Class<?> f72b;

    /* renamed from: c, reason: collision with root package name */
    private static Method f73c;
    private static Method d;
    private static Method e;
    private static Method f;
    private static Method g;
    private static Method h;
    private static Method i;
    private static Method j;
    private static Method k;
    private static Method l;
    private static Method m;
    private Object n;
    private Object o;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.n = null;
        this.o = null;
        c();
        try {
            Class<?> cls = f72b;
            if (cls != null) {
                this.n = android.ss.com.vboost.e.b.a(cls, Context.class).newInstance(context2);
            }
        } catch (Exception e2) {
            try {
                this.n = android.ss.com.vboost.e.b.a(f72b, new Class[0]).newInstance(new Object[0]);
            } catch (Exception unused) {
                android.ss.com.vboost.e.c.d("BoostFramework", "BoostFramework() : Exception_3 = " + e2);
            }
        }
    }

    private void c() {
        synchronized (h.class) {
            if (!f71a) {
                try {
                    android.ss.com.vboost.e.c.a("BoostFramework", "reflect android.util.BoostFramework class.");
                    f72b = android.ss.com.vboost.e.b.a("android.util.BoostFramework");
                    android.ss.com.vboost.e.c.a("BoostFramework", "reflect perfLockAcquire method.");
                    f73c = android.ss.com.vboost.e.b.a(f72b, "perfLockAcquire", Integer.TYPE, int[].class);
                    android.ss.com.vboost.e.c.a("BoostFramework", "reflect perfLockRelease method.");
                    e = android.ss.com.vboost.e.b.a(f72b, "perfLockRelease", new Class[0]);
                    f71a = true;
                    android.ss.com.vboost.e.c.b("BoostFramework", "QcomBoostFramework is loaded.");
                } catch (Exception e2) {
                    f71a = false;
                    android.ss.com.vboost.e.c.d("BoostFramework", "BoostFramework() : Exception_1 = " + e2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return f71a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i2, int... iArr) {
        int i3 = -1;
        try {
            Method method = f73c;
            if (method == null) {
                return -1;
            }
            i3 = ((Integer) ZeusTransformUtils.preCheckCast(method.invoke(this.n, Integer.valueOf(i2), iArr), Integer.class, "com.byted.broadcast.lite")).intValue();
            android.ss.com.vboost.e.c.b("BoostFramework", "invoke perfLockAcquire result " + i3 + " for " + i2 + " with " + Arrays.toString(iArr));
            return i3;
        } catch (Exception e2) {
            android.ss.com.vboost.e.c.d("BoostFramework", "Exception " + e2);
            return i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        int i2 = -1;
        try {
            Method method = e;
            if (method == null) {
                return -1;
            }
            i2 = ((Integer) ZeusTransformUtils.preCheckCast(method.invoke(this.n, new Object[0]), Integer.class, "com.byted.broadcast.lite")).intValue();
            android.ss.com.vboost.e.c.b("BoostFramework", "invoke perfLockRelease result " + i2);
            return i2;
        } catch (Exception e2) {
            android.ss.com.vboost.e.c.d("BoostFramework", "Exception " + e2);
            return i2;
        }
    }
}
