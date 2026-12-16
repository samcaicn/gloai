package f.k.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: HttpProxyCacheServerClients.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class g {
    public final AtomicInteger a = new AtomicInteger(0);
    public final String b;

    /* renamed from: c, reason: collision with root package name */
    public volatile e f1401c;

    /* renamed from: d, reason: collision with root package name */
    public final List<b> f1402d;

    /* renamed from: e, reason: collision with root package name */
    public final b f1403e;

    /* renamed from: f, reason: collision with root package name */
    public final c f1404f;

    /* compiled from: HttpProxyCacheServerClients.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class a extends Handler implements b {
        public final String a;
        public final List<b> b;

        public a(String str, List<b> list) {
            super(Looper.getMainLooper());
            this.a = str;
            this.b = list;
        }

        @Override // f.k.a.b
        public void a(File file, String str, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Iterator<b> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().a((File) message.obj, this.a, message.arg1);
            }
        }
    }

    public g(String str, c cVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f1402d = copyOnWriteArrayList;
        k.d(str);
        this.b = str;
        k.d(cVar);
        this.f1404f = cVar;
        this.f1403e = new a(str, copyOnWriteArrayList);
    }

    public final synchronized void a() {
        if (this.a.decrementAndGet() <= 0) {
            this.f1401c.m();
            this.f1401c = null;
        }
    }

    public int b() {
        return this.a.get();
    }

    public final e c() {
        String str = this.b;
        c cVar = this.f1404f;
        e eVar = new e(new h(str, cVar.f1389d, cVar.f1390e), new f.k.a.q.b(this.f1404f.a(this.b), this.f1404f.f1388c));
        eVar.t(this.f1403e);
        return eVar;
    }

    public void d(d dVar, Socket socket) {
        e();
        try {
            this.a.incrementAndGet();
            this.f1401c.s(dVar, socket);
        } finally {
            a();
        }
    }

    public final synchronized void e() {
        this.f1401c = this.f1401c == null ? c() : this.f1401c;
    }
}
