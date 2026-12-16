package ca.da.da;

/* compiled from: AbsSingleton.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class b<T> {

    /* renamed from: a, reason: collision with root package name */
    public volatile T f399a;

    public abstract T a(Object... objArr);

    public final T b(Object... objArr) {
        if (this.f399a == null) {
            synchronized (this) {
                if (this.f399a == null) {
                    this.f399a = a(objArr);
                }
            }
        }
        return this.f399a;
    }
}
