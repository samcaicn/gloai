package glide.w_.a.f.h_;

/* compiled from: DownLoadObserver.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d implements k.a.l {

    /* renamed from: a, reason: collision with root package name */
    public g f81445a;

    /* renamed from: b, reason: collision with root package name */
    public k.a.q.b f81446b;

    public d(g gVar) {
        this.f81445a = gVar;
    }

    public k.a.q.b a() {
        return this.f81446b;
    }

    @Override // k.a.l
    public void onComplete() {
    }

    @Override // k.a.l
    public void onError(Throwable th) {
        g gVar = this.f81445a;
        if (gVar != null) {
            gVar.onFail(th.toString());
        }
    }

    @Override // k.a.l
    public void onNext(Object obj) {
        g gVar = this.f81445a;
        if (gVar != null) {
            gVar.b();
        }
    }

    @Override // k.a.l
    public void onSubscribe(k.a.q.b bVar) {
        this.f81446b = bVar;
        g gVar = this.f81445a;
        if (gVar != null) {
            gVar.a();
        }
    }
}
