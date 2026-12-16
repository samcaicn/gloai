package q.a.a;

import android.os.Looper;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import q.a.a.f;
import q.a.a.g;

/* compiled from: EventBusBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class d {

    /* renamed from: m, reason: collision with root package name */
    public static final ExecutorService f480m = Executors.newCachedThreadPool();
    public boolean e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f482g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f483h;

    /* renamed from: j, reason: collision with root package name */
    public List<q.a.a.r.b> f485j;

    /* renamed from: k, reason: collision with root package name */
    public f f486k;

    /* renamed from: l, reason: collision with root package name */
    public g f487l;
    public boolean a = true;
    public boolean b = true;
    public boolean c = true;
    public boolean d = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f481f = true;

    /* renamed from: i, reason: collision with root package name */
    public ExecutorService f484i = f480m;

    public static Object a() {
        try {
            return Looper.getMainLooper();
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public f b() {
        f fVar = this.f486k;
        return fVar != null ? fVar : f.a.a();
    }

    public g c() {
        Object a;
        g gVar = this.f487l;
        if (gVar != null) {
            return gVar;
        }
        if (!q.a.a.q.a.c() || (a = a()) == null) {
            return null;
        }
        return new g.a((Looper) a);
    }
}
