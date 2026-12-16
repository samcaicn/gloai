package q.a.a;

/* compiled from: AsyncPoster.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a implements Runnable, k {

    /* renamed from: a, reason: collision with root package name */
    public final j f85504a = new j();

    /* renamed from: b, reason: collision with root package name */
    public final c f85505b;

    public a(c cVar) {
        this.f85505b = cVar;
    }

    @Override // q.a.a.k
    public void a(p pVar, Object obj) {
        this.f85504a.a(i.a(pVar, obj));
        this.f85505b.d().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        i b2 = this.f85504a.b();
        if (b2 == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f85505b.g(b2);
    }
}
