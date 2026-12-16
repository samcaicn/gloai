package ca.da.ca.ja;

/* compiled from: AbsSingleton.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class a<T> {

    /* renamed from: a, reason: collision with root package name */
    public volatile T f373a;

    public abstract T a(Object... objArr);

    public final T b(Object... objArr) {
        if (this.f373a == null) {
            synchronized (this) {
                if (this.f373a == null) {
                    this.f373a = a(objArr);
                }
            }
        }
        return this.f373a;
    }
}
