package com.yunke.whats4b.util;
 class WhatsAppUtil$2 implements okhttp3.Callback {
    final synthetic com.yunke.whats4b.util.WhatsAppUtil this$0;
    final synthetic android.content.Context val$context;

    WhatsAppUtil$2(com.yunke.whats4b.util.WhatsAppUtil p1, android.content.Context p2)
    {
        this.this$0 = p1;
        this.val$context = p2;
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
                String v4_10 = p5.body().string();
                com.yunke.util.YunkeLog.v("WhatsAppUtil", new StringBuilder().append("requestDomainUrl: response:").append(v4_10).toString());
                if (!android.text.TextUtils.isEmpty(v4_10)) {
                    android.content.Context v5_6 = new org.json.JSONObject(v4_10);
                    if (v5_6.optString("code").equals("10000")) {
                        String v4_5 = v5_6.optString("data");
                        if (!android.text.TextUtils.isEmpty(v4_5)) {
                            String v4_8 = new org.json.JSONObject(v4_5).optString("domain");
                            if (!android.text.TextUtils.isEmpty(v4_8)) {
                                com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceString(this.val$context, 0, "whatsAppInfo", "whatsAppDomainUrl", v4_8);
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
