package com.yunke.shenlanvoice.http;
public final synthetic class ObservableUtils$$ExternalSyntheticLambda11 implements io.reactivex.rxjava3.functions.Action {
    public final synthetic java.util.concurrent.atomic.AtomicInteger f$0;
    public final synthetic java.util.List f$1;
    public final synthetic int f$2;
    public final synthetic Runnable f$3;

    public synthetic ObservableUtils$$ExternalSyntheticLambda11(java.util.concurrent.atomic.AtomicInteger p1, java.util.List p2, int p3, Runnable p4)
    {
        this.f$0 = p1;
        this.f$1 = p2;
        this.f$2 = p3;
        this.f$3 = p4;
        return;
    }

    public final void run()
    {
        com.yunke.shenlanvoice.http.ObservableUtils.lambda$batchProcess$6(this.f$0, this.f$1, this.f$2, this.f$3);
        return;
    }
}
