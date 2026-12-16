package e.b.a.i;

import android.accounts.Account;
import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: DeviceRegisterParameterFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j {

    /* renamed from: c, reason: collision with root package name */
    public static volatile ConcurrentHashMap<g, j> f303c = new ConcurrentHashMap<>();

    /* renamed from: d, reason: collision with root package name */
    public static Account f304d;
    public volatile e.b.a.m.k a;
    public e.b.a.l.a b;

    public static e.b.a.m.k a(Context context, g gVar) {
        j jVar = f303c.get(gVar);
        if (jVar == null) {
            synchronized (j.class) {
                jVar = f303c.get(gVar);
                if (jVar == null) {
                    if (context != null) {
                        jVar = new j();
                        jVar.b = new e.b.a.l.a(context);
                        if (jVar.a == null) {
                            jVar.a = new e.b.a.m.f(context, gVar, jVar.b);
                            if (f304d != null) {
                                ((e.b.a.m.f) jVar.a).c(f304d);
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("context == null");
                    }
                }
            }
        }
        return jVar.a;
    }

    public static boolean b(Context context) {
        e.b.a.m.r.b("DeviceRegisterParameterFactory isNewUserMode false. context=" + context + " isDebugChannel()=false");
        return false;
    }
}
