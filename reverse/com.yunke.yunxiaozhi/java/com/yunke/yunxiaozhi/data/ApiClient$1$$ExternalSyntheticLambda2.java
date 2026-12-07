package com.yunke.yunxiaozhi.data;
public final synthetic class ApiClient$1$$ExternalSyntheticLambda2 implements java.lang.Runnable {
    public final synthetic com.yunke.yunxiaozhi.data.ApiClient$JsonCallback f$0;
    public final synthetic org.json.JSONObject f$1;

    public synthetic ApiClient$1$$ExternalSyntheticLambda2(com.yunke.yunxiaozhi.data.ApiClient$JsonCallback p1, org.json.JSONObject p2)
    {
        this.f$0 = p1;
        this.f$1 = p2;
        return;
    }

    public final void run()
    {
        com.yunke.yunxiaozhi.data.ApiClient$1.lambda$onResponse$2(this.f$0, this.f$1);
        return;
    }
}
