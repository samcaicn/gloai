package f.h.b.a.b.i;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: LogEventManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c {

    /* renamed from: e, reason: collision with root package name */
    public static long f1328e = 30000;
    public d a;
    public volatile boolean b;

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f1329c;

    /* renamed from: d, reason: collision with root package name */
    public CopyOnWriteArraySet<f.h.b.a.b.i.b> f1330d;

    /* compiled from: LogEventManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Iterator<f.h.b.a.b.i.b> it = c.this.f1330d.iterator();
                while (it.hasNext()) {
                    it.next().onTimeEvent(System.currentTimeMillis());
                }
                if (c.this.b) {
                    c.this.a.f(this, c.f1328e);
                }
            } catch (OutOfMemoryError unused) {
            }
        }
    }

    /* compiled from: LogEventManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class b {
        public static final c a = new c(null);
    }

    public /* synthetic */ c(a aVar) {
        this();
    }

    public static c a() {
        return b.a;
    }

    public void b(f.h.b.a.b.i.b bVar) {
        if (bVar != null) {
            try {
                this.f1330d.add(bVar);
                if (this.b) {
                    this.a.h(this.f1329c);
                    this.a.f(this.f1329c, f1328e);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public c() {
        this.b = true;
        this.f1329c = new a();
        this.f1330d = new CopyOnWriteArraySet<>();
        d dVar = new d("LogSendManager-Thread");
        this.a = dVar;
        dVar.c();
    }
}
