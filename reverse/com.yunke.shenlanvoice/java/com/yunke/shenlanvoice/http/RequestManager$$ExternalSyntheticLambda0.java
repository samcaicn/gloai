package com.yunke.shenlanvoice.http;
public final synthetic class RequestManager$$ExternalSyntheticLambda0 implements io.reactivex.rxjava3.core.ObservableOnSubscribe {
    public final synthetic okhttp3.Call f$0;
    public final synthetic long f$1;
    public final synthetic okhttp3.Request f$2;
    public final synthetic String f$3;
    public final synthetic java.util.Map f$4;
    public final synthetic java.util.Map f$5;
    public final synthetic String f$6;
    public final synthetic okhttp3.Response[] f$7;
    public final synthetic long[] f$8;

    public synthetic RequestManager$$ExternalSyntheticLambda0(okhttp3.Call p1, long p2, okhttp3.Request p4, String p5, java.util.Map p6, java.util.Map p7, String p8, okhttp3.Response[] p9, long[] p10)
    {
        this.f$0 = p1;
        this.f$1 = p2;
        this.f$2 = p4;
        this.f$3 = p5;
        this.f$4 = p6;
        this.f$5 = p7;
        this.f$6 = p8;
        this.f$7 = p9;
        this.f$8 = p10;
        return;
    }

    public final void subscribe(io.reactivex.rxjava3.core.ObservableEmitter p12)
    {
        com.yunke.shenlanvoice.http.RequestManager.lambda$okHttpRequest$0(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, p12);
        return;
    }
}
