package com.yunke.shenlanvoice.http;
public final synthetic class RequestManager$$ExternalSyntheticLambda1 implements io.reactivex.rxjava3.functions.Consumer {
    public final synthetic okhttp3.Request f$0;
    public final synthetic String f$1;
    public final synthetic java.util.Map f$2;
    public final synthetic java.util.Map f$3;
    public final synthetic long[] f$4;
    public final synthetic String f$5;
    public final synthetic okhttp3.Response[] f$6;
    public final synthetic com.yunke.shenlanvoice.http.RequestListener f$7;

    public synthetic RequestManager$$ExternalSyntheticLambda1(okhttp3.Request p1, String p2, java.util.Map p3, java.util.Map p4, long[] p5, String p6, okhttp3.Response[] p7, com.yunke.shenlanvoice.http.RequestListener p8)
    {
        this.f$0 = p1;
        this.f$1 = p2;
        this.f$2 = p3;
        this.f$3 = p4;
        this.f$4 = p5;
        this.f$5 = p6;
        this.f$6 = p7;
        this.f$7 = p8;
        return;
    }

    public final void accept(Object p10)
    {
        com.yunke.shenlanvoice.http.RequestManager.lambda$okHttpRequest$1(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, p10);
        return;
    }
}
