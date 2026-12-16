package o.l0;

/* compiled from: NamedRunnable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class d implements Runnable {
    public final String a;

    public d(String str, Object... objArr) {
        this.a = e.p(str, objArr);
    }

    public abstract void k();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.a);
        try {
            k();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
