package com.yunke.whats4b;
 class NetRequest$5 implements okhttp3.Callback {
    final synthetic com.yunke.whats4b.NetRequest this$0;
    final synthetic android.content.Context val$context;
    final synthetic android.os.Handler val$handler;
    final synthetic boolean val$isAnalyze;

    NetRequest$5(com.yunke.whats4b.NetRequest p1, android.content.Context p2, boolean p3, android.os.Handler p4)
    {
        this.this$0 = p1;
        this.val$context = p2;
        this.val$isAnalyze = p3;
        this.val$handler = p4;
        return;
    }

    public void onFailure(okhttp3.Call p1, java.io.IOException p2)
    {
        return;
    }

    public void onResponse(okhttp3.Call p4, okhttp3.Response p5)
    {
        try {
            if (p5.isSuccessful()) {
                android.os.Handler v4_12 = p5.body().string();
                com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("requestDomainUrl: response:").append(v4_12).toString());
                if (!android.text.TextUtils.isEmpty(v4_12)) {
                    int v5_6 = new org.json.JSONObject(v4_12);
                    if (v5_6.optString("code").equals("10000")) {
                        android.os.Handler v4_5 = v5_6.optString("data");
                        if (!android.text.TextUtils.isEmpty(v4_5)) {
                            android.os.Handler v4_8 = new org.json.JSONObject(v4_5).optString("domain");
                            if (!android.text.TextUtils.isEmpty(v4_8)) {
                                com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceString(this.val$context, 0, "whatsAppInfo", "whatsAppDomainUrl", v4_8);
                                if (this.val$isAnalyze) {
                                    this.val$handler.sendEmptyMessage(1);
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", "requestDomainUrl: response is null");
                    return;
                }
            }
        } catch (Exception) {
        }
        return;
    }
}
