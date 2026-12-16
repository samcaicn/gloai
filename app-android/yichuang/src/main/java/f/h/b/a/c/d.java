package f.h.b.a.c;

import android.content.Context;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: LogQueue.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class d {

    /* renamed from: f, reason: collision with root package name */
    public static d f1346f;
    public final Context a;
    public final Map<String, a> b;

    /* renamed from: c, reason: collision with root package name */
    public final f f1347c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f1348d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList<b> f1349e;

    public d(Context context) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f1348d = atomicBoolean;
        LinkedList<b> linkedList = new LinkedList<>();
        this.f1349e = linkedList;
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = new ConcurrentHashMap();
        f fVar = new f(applicationContext, this, linkedList, atomicBoolean);
        this.f1347c = fVar;
        fVar.start();
    }

    public static d a(Context context) {
        if (f1346f == null) {
            synchronized (d.class) {
                if (f1346f == null) {
                    f1346f = new d(context);
                }
            }
        }
        return f1346f;
    }

    public static void c(String str) {
    }

    public static void e(String str, String str2) {
    }

    public Map<String, a> b() {
        return this.b;
    }

    public void d(String str, a aVar) {
        if (h() || aVar == null) {
            return;
        }
        this.b.put(str, aVar);
    }

    public boolean f(String str, byte[] bArr) {
        if (h() || bArr == null || bArr.length <= 0 || g(str) == null) {
            return false;
        }
        synchronized (this.f1349e) {
            if (this.f1348d.get()) {
                return false;
            }
            if (this.f1349e.size() >= 2000) {
                this.f1349e.poll();
            }
            boolean add = this.f1349e.add(new b(str, bArr));
            this.f1347c.a();
            return add;
        }
    }

    public a g(String str) {
        return this.b.get(str);
    }

    public boolean h() {
        return this.f1348d.get();
    }
}
