package com.yunke.shenlanvoice.http;
public final synthetic class ObservableUtils$$ExternalSyntheticLambda15 implements io.reactivex.rxjava3.functions.Function {
    public final synthetic io.reactivex.rxjava3.functions.Consumer f$0;
    public final synthetic java.util.concurrent.atomic.AtomicInteger f$1;
    public final synthetic int f$2;
    public final synthetic Runnable f$3;

    public synthetic ObservableUtils$$ExternalSyntheticLambda15(io.reactivex.rxjava3.functions.Consumer p1, java.util.concurrent.atomic.AtomicInteger p2, int p3, Runnable p4)
    {
        this.f$0 = p1;
        this.f$1 = p2;
        this.f$2 = p3;
        this.f$3 = p4;
        return;
    }

    public final Object apply(Object p5)
    {
        return com.yunke.shenlanvoice.http.ObservableUtils.lambda$batchProcess$7(this.f$0, this.f$1, this.f$2, this.f$3, ((java.util.List) p5));
    }
}
