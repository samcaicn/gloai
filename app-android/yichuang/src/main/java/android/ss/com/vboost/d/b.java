package android.ss.com.vboost.d;

import java.util.concurrent.Callable;

/* compiled from: NotifyProviderTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b implements Callable<Integer> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f122a = "b";

    /* renamed from: b, reason: collision with root package name */
    private final d f123b;

    public b(d dVar) {
        this.f123b = dVar;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Integer call() throws Exception {
        if (android.ss.com.vboost.c.c.a().a(this.f123b)) {
            if (!this.f123b.i) {
                android.ss.com.vboost.c.c.a().b(this.f123b);
            } else {
                android.ss.com.vboost.c.c.a().c(this.f123b);
            }
        } else {
            android.ss.com.vboost.e.c.a(f122a, "no provider support this ability " + this.f123b.f127a);
        }
        f.a().a(this.f123b, false);
        return null;
    }
}
