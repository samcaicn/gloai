package com.yunke.yunxiaozhi.data;
 class ApiClient$1 implements okhttp3.Callback {
    final synthetic com.yunke.yunxiaozhi.data.ApiClient$JsonCallback val$cb;
    final synthetic long val$startNs;
    final synthetic String val$url;

    ApiClient$1(long p1, String p3, com.yunke.yunxiaozhi.data.ApiClient$JsonCallback p4)
    {
        this.val$startNs = p1;
        this.val$url = p3;
        this.val$cb = p4;
        return;
    }

    static synthetic void lambda$onFailure$0(com.yunke.yunxiaozhi.data.ApiClient$JsonCallback p0, java.io.IOException p1)
    {
        p0.onError(p1.getMessage());
        return;
    }

    static synthetic void lambda$onResponse$1(com.yunke.yunxiaozhi.data.ApiClient$JsonCallback p0, String p1)
    {
        p0.onError(p1);
        return;
    }

    static synthetic void lambda$onResponse$2(com.yunke.yunxiaozhi.data.ApiClient$JsonCallback p0, org.json.JSONObject p1)
    {
        p0.onSuccess(p1);
        return;
    }

    static synthetic void lambda$onResponse$3(com.yunke.yunxiaozhi.data.ApiClient$JsonCallback p1)
    {
        p1.onError("RESPONSE_PARSE_ERROR");
        return;
    }

    public void onFailure(okhttp3.Call p5, java.io.IOException p6)
    {
        com.yunke.yunxiaozhi.common.XzLog.e("网络", new StringBuilder("<-- ERR ").append(com.yunke.yunxiaozhi.common.XzLog.sanitizeUrl(this.val$url)).append(" (").append(java.util.concurrent.TimeUnit.NANOSECONDS.toMillis((System.nanoTime() - this.val$startNs))).append("ms) ").append(p6.getMessage()).toString());
        if (this.val$cb != null) {
            com.yunke.yunxiaozhi.data.ApiClient.access$000().post(new com.yunke.yunxiaozhi.data.ApiClient$1$$ExternalSyntheticLambda0(this.val$cb, p6));
        }
        return;
    }

    public void onResponse(okhttp3.Call p10, okhttp3.Response p11)
    {
        long v2_1 = java.util.concurrent.TimeUnit.NANOSECONDS.toMillis((System.nanoTime() - this.val$startNs));
        try {
            com.yunke.yunxiaozhi.data.ApiClient$JsonCallback v4_5;
            if (p11.body() == null) {
                v4_5 = "";
                if (p11.isSuccessful()) {
                    org.json.JSONObject v11_15;
                    com.yunke.yunxiaozhi.common.XzLog.i("网络", new StringBuilder("<-- HTTP ").append(p11.code()).append(" ").append(com.yunke.yunxiaozhi.common.XzLog.sanitizeUrl(this.val$url)).append(" (").append(v2_1).append("ms) body=").append(com.yunke.yunxiaozhi.common.XzLog.sanitizeBodyText(v4_5)).toString());
                    if (!android.text.TextUtils.isEmpty(v4_5)) {
                        v11_15 = new org.json.JSONObject(v4_5);
                    } else {
                        v11_15 = new org.json.JSONObject();
                    }
                    if (this.val$cb != null) {
                        com.yunke.yunxiaozhi.data.ApiClient.access$000().post(new com.yunke.yunxiaozhi.data.ApiClient$1$$ExternalSyntheticLambda2(this.val$cb, v11_15));
                    }
                } else {
                    com.yunke.yunxiaozhi.common.XzLog.e("网络", new StringBuilder("<-- HTTP ").append(p11.code()).append(" ").append(com.yunke.yunxiaozhi.common.XzLog.sanitizeUrl(this.val$url)).append(" (").append(v2_1).append("ms) body=").append(com.yunke.yunxiaozhi.common.XzLog.sanitizeBodyText(v4_5)).toString());
                    if (this.val$cb != null) {
                        com.yunke.yunxiaozhi.data.ApiClient.access$000().post(new com.yunke.yunxiaozhi.data.ApiClient$1$$ExternalSyntheticLambda1(this.val$cb, new StringBuilder("HTTP ").append(p11.code()).toString()));
                    }
                    return;
                }
            } else {
                v4_5 = p11.body().string();
            }
        } catch (org.json.JSONObject v11_2) {
            com.yunke.yunxiaozhi.common.XzLog.e("网络", new StringBuilder("<-- PARSE_ERR ").append(com.yunke.yunxiaozhi.common.XzLog.sanitizeUrl(this.val$url)).append(" (").append(v2_1).append("ms)").toString(), v11_2);
            if (this.val$cb != null) {
                com.yunke.yunxiaozhi.data.ApiClient.access$000().post(new com.yunke.yunxiaozhi.data.ApiClient$1$$ExternalSyntheticLambda3(this.val$cb));
            }
        }
        return;
    }
}
