package android.ss.com.vboost.b;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: MTKPerfInterface.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f implements c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f65a = "f";

    /* renamed from: b, reason: collision with root package name */
    private static g f66b = null;

    /* renamed from: c, reason: collision with root package name */
    private static int f67c = 1000;
    private static int d = 10;
    private static int e = -1;
    private static boolean f = false;
    private static int g = 8;
    private static int h = 1500000;
    private static int i = 2000000;
    private ScheduledExecutorService j = null;

    private void c() {
        g = e.b();
        h = e.a(0);
        i = e.a(6);
    }

    @Override // android.ss.com.vboost.b.c
    public boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (f66b == null) {
            g gVar = new g(context2);
            f66b = gVar;
            if (gVar.a()) {
                f67c = f66b.a(0);
                d = f66b.a(3);
                int b2 = f66b.b();
                e = b2;
                if (b2 == -1) {
                    android.ss.com.vboost.e.c.c(f65a, "it not support PerfService!");
                    return false;
                }
                c();
                android.ss.com.vboost.e.c.b(f65a, "MTKPerfInterface init.");
                return true;
            }
        }
        return false;
    }

    @Override // android.ss.com.vboost.b.c
    public void a() {
        d();
        g gVar = f66b;
        if (gVar != null) {
            int b2 = gVar.b();
            e = b2;
            if (-1 != b2) {
                android.ss.com.vboost.e.c.a(f65a, "try boost");
                f66b.a(e, 10, 3, -1, -1, -1);
                f66b.a(e, 1, g, -1, -1, -1);
                f66b.a(e, 4, i, -1, -1, -1);
                f66b.a(e, 6, i, h, -1, -1);
                f66b.a(e, 23, 1000, -1, -1, -1);
                f66b.a(e, 30000);
            }
        }
    }

    @Override // android.ss.com.vboost.b.c
    public void a(long j) {
        d();
        g gVar = f66b;
        if (gVar != null) {
            int b2 = gVar.b();
            e = b2;
            if (-1 != b2) {
                android.ss.com.vboost.e.c.a(f65a, "try boost timeout " + j);
                f66b.a(e, 10, 3, -1, -1, -1);
                f66b.a(e, 1, g, -1, -1, -1);
                f66b.a(e, 4, i, -1, -1, -1);
                f66b.a(e, 6, i, h, -1, -1);
                f66b.a(e, 23, 1000, -1, -1, -1);
                f66b.a(e, (int) j);
            }
        }
    }

    @Override // android.ss.com.vboost.b.c
    public void b(long j) {
        d();
        g gVar = f66b;
        if (gVar != null) {
            int b2 = gVar.b();
            e = b2;
            if (-1 != b2) {
                android.ss.com.vboost.e.c.a(f65a, "try boost storage");
                f66b.a(e, 10, 3, -1, -1, -1);
                f66b.a(e, (int) j);
            }
        }
    }

    @Override // android.ss.com.vboost.b.c
    public void c(long j) {
        d();
        g gVar = f66b;
        if (gVar != null) {
            int b2 = gVar.b();
            e = b2;
            if (-1 != b2) {
                android.ss.com.vboost.e.c.a(f65a, "try boost gpu");
                f66b.a(e, 10, 3, -1, -1, -1);
                f66b.a(e, 8, d, -1, -1, -1);
                f66b.a(e, (int) j);
            }
        }
    }

    @Override // android.ss.com.vboost.b.c
    public void b() {
        d();
        android.ss.com.vboost.e.c.a(f65a, "release");
    }

    private void d() {
        int i2 = e;
        if (i2 != -1) {
            f66b.b(i2);
            android.ss.com.vboost.e.c.a(f65a, "userDisableIfNeed  sCurPerfHandle = " + e);
        }
    }
}
