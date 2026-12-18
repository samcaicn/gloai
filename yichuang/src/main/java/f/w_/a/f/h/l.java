package f.w_.a.f.h_;

/* compiled from: ResumeDownLoadObserver.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class l implements k.a.l<e> {

    /* renamed from: d, reason: collision with root package name */
    public k.a.q.b f81463d;
    public e downloadInfo;

    @Override // k.a.l
    public void onError(Throwable th) {
        th.printStackTrace();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    public void onNext(e eVar) {
        this.downloadInfo = eVar;
    }

    @Override // k.a.l
    public abstract /* bridge */ /* synthetic */ void onNext(e eVar);

    @Override // k.a.l
    public void onSubscribe(k.a.q.b bVar) {
        this.f81463d = bVar;
    }
}
