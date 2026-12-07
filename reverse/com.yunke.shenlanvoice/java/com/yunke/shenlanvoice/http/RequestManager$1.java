package com.yunke.shenlanvoice.http;
 class RequestManager$1 implements okhttp3.Callback {
    final synthetic long[] val$currentTime;
    final synthetic io.reactivex.rxjava3.core.ObservableEmitter val$emitter;
    final synthetic java.util.Map val$fileParams;
    final synthetic String val$jsonParams;
    final synthetic java.util.Map val$mapParams;
    final synthetic okhttp3.Request val$okRequest;
    final synthetic String val$requestUrl;
    final synthetic okhttp3.Response[] val$sigResponse;
    final synthetic long val$timeStamp;

    RequestManager$1(long p1, okhttp3.Request p3, String p4, java.util.Map p5, java.util.Map p6, String p7, io.reactivex.rxjava3.core.ObservableEmitter p8, okhttp3.Response[] p9, long[] p10)
    {
        this.val$timeStamp = p1;
        this.val$okRequest = p3;
        this.val$jsonParams = p4;
        this.val$mapParams = p5;
        this.val$fileParams = p6;
        this.val$requestUrl = p7;
        this.val$emitter = p8;
        this.val$sigResponse = p9;
        this.val$currentTime = p10;
        return;
    }

    public void onFailure(okhttp3.Call p7, java.io.IOException p8)
    {
        String[] v3_1 = new String[1];
        v3_1[0] = new StringBuilder().append("请求时间：").append((System.currentTimeMillis() - this.val$timeStamp)).append("\nerror:onFailure\n").append(this.val$requestUrl).append("\n").append(com.yunke.shenlanvoice.http.RequestManager.access$200(this.val$okRequest)).append(com.yunke.shenlanvoice.http.RequestManager.access$100(this.val$okRequest, this.val$jsonParams, this.val$mapParams, this.val$fileParams)).append(p8.getMessage()).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v3_1);
        this.val$emitter.onNext(new StringBuilder().append("onError_onFailure").append(p8.getMessage()).toString());
        return;
    }

    public void onResponse(okhttp3.Call p9, okhttp3.Response p10)
    {
        String v0_1 = p10.body().string();
        StringBuilder v1_0 = p10.code();
        this.val$sigResponse[0] = p10;
        this.val$currentTime[0] = (System.currentTimeMillis() - this.val$timeStamp);
        try {
            if ((!p10.isSuccessful()) || (android.text.TextUtils.isEmpty(v0_1))) {
                com.yunke.shenlanvoice.http.RequestManager.access$400(new StringBuilder().append(v1_0).append("").toString(), v0_1, this.val$requestUrl);
                this.val$emitter.onNext(new StringBuilder().append("onError_onResponse").append(v1_0).append("\n").append(v0_1).toString());
            } else {
                this.val$emitter.onNext(v0_1);
                com.yunke.shenlanvoice.model.BaseResponse v10_12 = ((com.yunke.shenlanvoice.model.BaseResponse) com.yunke.shenlanvoice.http.GsonUtils.object(v0_1, com.yunke.shenlanvoice.model.BaseResponse));
                if ((v10_12 != null) && (!android.text.TextUtils.isEmpty(v10_12.getCode()))) {
                    com.yunke.shenlanvoice.http.RequestManager.access$300(v10_12, this.val$requestUrl);
                }
            }
        } catch (com.yunke.shenlanvoice.model.BaseResponse v10_13) {
            String v0_8 = new String[1];
            v0_8[0] = new StringBuilder().append("打印数据：").append(v1_0).append("\n请求时间：").append(this.val$currentTime[0]).append(String v9_0).append(this.val$requestUrl).append("\n").append(v10_13.getMessage()).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v0_8);
        }
        return;
    }
}
