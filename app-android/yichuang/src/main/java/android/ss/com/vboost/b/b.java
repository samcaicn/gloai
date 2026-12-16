package android.ss.com.vboost.b;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CHRYPerfInterface.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b implements c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f55a = "b";

    /* renamed from: b, reason: collision with root package name */
    private static a f56b;

    @Override // android.ss.com.vboost.b.c
    public boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (f56b == null) {
            f56b = new a(context2);
        }
        if (!f56b.a()) {
            return false;
        }
        android.ss.com.vboost.e.c.b(f55a, "CHRYPerfInterface init.");
        return true;
    }

    @Override // android.ss.com.vboost.b.c
    public void a() {
        if (f56b != null) {
            android.ss.com.vboost.e.c.a(f55a, "try boost");
            f56b.a(30000L);
        }
    }

    @Override // android.ss.com.vboost.b.c
    public void a(long j) {
        if (f56b != null) {
            android.ss.com.vboost.e.c.a(f55a, "try boost timeout " + j);
            f56b.a(j);
        }
    }

    @Override // android.ss.com.vboost.b.c
    public void b(long j) {
        if (f56b != null) {
            android.ss.com.vboost.e.c.a(f55a, "try boost storage with timeout " + j);
            f56b.a(j);
        }
    }

    @Override // android.ss.com.vboost.b.c
    public void c(long j) {
        if (f56b != null) {
            android.ss.com.vboost.e.c.a(f55a, "try boost gpu with timeout " + j);
            f56b.a(j);
        }
    }

    @Override // android.ss.com.vboost.b.c
    public void b() {
        android.ss.com.vboost.e.c.a(f55a, "release");
    }
}
