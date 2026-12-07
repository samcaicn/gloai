package com.yunke.shenlanvoice.http;
public final synthetic class ObservableUtils$$ExternalSyntheticLambda14 implements io.reactivex.rxjava3.functions.Function {
    public final synthetic io.reactivex.rxjava3.functions.Consumer f$0;
    public final synthetic int f$1;

    public synthetic ObservableUtils$$ExternalSyntheticLambda14(io.reactivex.rxjava3.functions.Consumer p1, int p2)
    {
        this.f$0 = p1;
        this.f$1 = p2;
        return;
    }

    public final Object apply(Object p3)
    {
        return com.yunke.shenlanvoice.http.ObservableUtils.lambda$processListWithDelay$10(this.f$0, this.f$1, p3);
    }
}
