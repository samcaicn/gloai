package com.yunke.yunxiaozhi.data;
public final synthetic class ApiClient$1$$ExternalSyntheticLambda0 implements java.lang.Runnable {
    public final synthetic com.yunke.yunxiaozhi.data.ApiClient$JsonCallback f$0;
    public final synthetic java.io.IOException f$1;

    public synthetic ApiClient$1$$ExternalSyntheticLambda0(com.yunke.yunxiaozhi.data.ApiClient$JsonCallback p1, java.io.IOException p2)
    {
        this.f$0 = p1;
        this.f$1 = p2;
        return;
    }

    public final void run()
    {
        com.yunke.yunxiaozhi.data.ApiClient$1.lambda$onFailure$0(this.f$0, this.f$1);
        return;
    }
}
