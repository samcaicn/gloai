package ab.yu.ab.Vb;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class e {
    private static final List<ab.yu.ab.Hx.c> a = new ArrayList();
    private static final List<ab.yu.ab.Hx.c> b = new ArrayList();
    private static final List<String> c = new ArrayList();

    private e() {
    }

    public static String a(ab.yu.ab.ZP.b bVar) {
        String e;
        synchronized (e.class) {
            ab.yu.ab.Hx.c b2 = b(bVar);
            a(b2, true);
            e = b2.e();
        }
        return e;
    }

    private static ab.yu.ab.Hx.c b(ab.yu.ab.ZP.b bVar) {
        ab.yu.ab.yu.b.c("createInst-pending=%d,running=%s", Integer.valueOf(a.size()), Integer.valueOf(b.size()));
        String valueOf = String.valueOf((bVar.i() + bVar.getUrl()).hashCode());
        boolean b2 = b(a, valueOf);
        if (b2) {
            ab.yu.ab.yu.b.d("conflict with a pending job=%s", valueOf);
        }
        if (!b2 && (b2 = b(b, valueOf))) {
            ab.yu.ab.yu.b.d("conflict with a running job=%s", valueOf);
        }
        j jVar = new j(bVar);
        ab.yu.ab.Hx.c gVar = bVar.g() ? new g(jVar, valueOf, bVar.c()) : new f(jVar, valueOf);
        if (b2) {
            gVar.a(true);
        }
        a.add(gVar);
        ab.yu.ab.yu.b.c("job queued=%s", valueOf);
        return gVar;
    }

    private static ab.yu.ab.Hx.c c(List<ab.yu.ab.Hx.c> list, String str) {
        for (ab.yu.ab.Hx.c cVar : list) {
            if (cVar.e().equals(str)) {
                return cVar;
            }
        }
        return null;
    }

    private static void a(String str) {
        synchronized (e.class) {
            if (c.remove(str)) {
                ab.yu.ab.yu.b.c("running job is stopped");
            }
            a(b, str);
            ab.yu.ab.Hx.c c2 = c(a, str);
            if (c2 != null && c2.c()) {
                c2.a(false);
            }
            a();
        }
    }

    private static boolean b(List<ab.yu.ab.Hx.c> list, String str) {
        return c(list, str) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(boolean z) {
        synchronized (e.class) {
            if (!z) {
                try {
                    a();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static void a() {
        for (ab.yu.ab.Hx.c cVar : a) {
            if (!cVar.c() && cVar.b() && a(cVar, false)) {
                return;
            }
        }
    }

    private static boolean a(final ab.yu.ab.Hx.c cVar, boolean z) {
        if (!b.isEmpty()) {
            if (z) {
                cVar.d();
            }
            return false;
        }
        ab.yu.ab.yu.b.b("startJob_1:p=%d,r=%d", Integer.valueOf(a.size()), Integer.valueOf(b.size()));
        a.remove(cVar);
        b.add(cVar);
        ab.yu.ab.yu.b.b("startJob_2:p=%d,r=%d", Integer.valueOf(a.size()), Integer.valueOf(b.size()));
        new Thread(new Runnable() { // from class: ab.yu.ab.Vb.-$$Lambda$e$r0RNVT9Ca0XgcCBCTEH6gjWrhoc
            @Override // java.lang.Runnable
            public final void run() {
                e.a(ab.yu.ab.Hx.c.this);
            }
        }).start();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(ab.yu.ab.Hx.c cVar) {
        cVar.a();
        a(cVar.e());
    }

    private static ab.yu.ab.Hx.c a(List<ab.yu.ab.Hx.c> list, String str) {
        for (ab.yu.ab.Hx.c cVar : list) {
            if (cVar.e().equals(str)) {
                list.remove(cVar);
                return cVar;
            }
        }
        return null;
    }
}
