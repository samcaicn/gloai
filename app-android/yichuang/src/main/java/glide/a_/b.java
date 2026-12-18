package glide.a_;

/* compiled from: NamedRunnable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class b implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    protected final String f75002b;

    public b(String str, Object... objArr) {
        this.f75002b = c.a(str, objArr);
    }

    public abstract void c();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f75002b);
        try {
            c();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
