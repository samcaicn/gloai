package l.k.d;

import l.m.b.f;

/* compiled from: JDK7PlatformImplementations.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a extends l.k.a {
    @Override // l.k.a
    public void a(Throwable th, Throwable th2) {
        f.f(th, "cause");
        f.f(th2, "exception");
        th.addSuppressed(th2);
    }
}
