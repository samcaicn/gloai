package android.ss.com.vboost.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DirectCaller.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f121a = "a";

    a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object a(d dVar) {
        Object obj;
        if (android.ss.com.vboost.c.c.a().a(dVar)) {
            if (!dVar.i) {
                obj = android.ss.com.vboost.c.c.a().b(dVar);
            } else {
                obj = android.ss.com.vboost.c.c.a().c(dVar);
            }
        } else {
            android.ss.com.vboost.e.c.c(f121a, "not support this capability!" + dVar.f127a);
            obj = null;
        }
        f.a().a(dVar);
        return obj;
    }
}
