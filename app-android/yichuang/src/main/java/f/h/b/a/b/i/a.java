package f.h.b.a.b.i;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: AsyncEventManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {

    /* renamed from: e, reason: collision with root package name */
    public static long f1325e = 30000;
    public d a;
    public volatile boolean b;

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f1326c;

    /* renamed from: d, reason: collision with root package name */
    public CopyOnWriteArraySet<f.h.b.a.b.i.b> f1327d;

    /* compiled from: AsyncEventManager.java */
    /* renamed from: f.h.b.a.b.i.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class RunnableC0073a implements Runnable {
        public RunnableC0073a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Iterator<f.h.b.a.b.i.b> it = a.this.f1327d.iterator();
                while (it.hasNext()) {
                    it.next().onTimeEvent(System.currentTimeMillis());
                }
                if (a.this.b) {
                    a.this.a.f(this, a.f1325e);
                }
            } catch (OutOfMemoryError unused) {
            }
        }
    }

    /* compiled from: AsyncEventManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class b {
        public static final a a = new a(null);
    }

    public /* synthetic */ a(RunnableC0073a runnableC0073a) {
        this();
    }

    public static a a() {
        return b.a;
    }

    public void b(f.h.b.a.b.i.b bVar) {
        if (bVar != null) {
            try {
                this.f1327d.add(bVar);
                if (this.b) {
                    this.a.h(this.f1326c);
                    this.a.f(this.f1326c, f1325e);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void c(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.a.e(runnable);
    }

    public void d(Runnable runnable, long j) {
        if (runnable == null) {
            return;
        }
        this.a.f(runnable, j);
    }

    public a() {
        this.b = true;
        this.f1326c = new RunnableC0073a();
        this.f1327d = new CopyOnWriteArraySet<>();
        d dVar = new d("AsyncEventManager-Thread");
        this.a = dVar;
        dVar.c();
    }
}
