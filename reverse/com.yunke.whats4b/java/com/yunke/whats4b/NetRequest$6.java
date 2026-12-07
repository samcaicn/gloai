package com.yunke.whats4b;
 class NetRequest$6 implements okhttp3.Callback {
    final synthetic com.yunke.whats4b.NetRequest this$0;
    final synthetic android.content.Context val$context;
    final synthetic android.os.Handler val$handler;

    NetRequest$6(com.yunke.whats4b.NetRequest p1, android.content.Context p2, android.os.Handler p3)
    {
        this.this$0 = p1;
        this.val$context = p2;
        this.val$handler = p3;
        return;
    }

    public void onFailure(okhttp3.Call p1, java.io.IOException p2)
    {
        return;
    }

    public void onResponse(okhttp3.Call p7, okhttp3.Response p8)
    {
        try {
            int v0_5 = p8.body().string();
        } catch (android.content.Context v8_9) {
            com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("checkProductStatus caught > ").append(v8_9.toString()).toString(), v8_9);
            return;
        }
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("checkProductStatus result:").append(v0_5).toString());
            if (p8.code() != 404) {
                android.content.Context v8_3 = new org.json.JSONObject(v0_5);
                if (!v8_3.optString("code").equals("10000")) {
                    return;
                } else {
                    if (v8_3.optInt("data", -1) != 0) {
                        com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceBoolean(this.val$context, 0, "phoneInfo", "productState1", Boolean.valueOf(1));
                        return;
                    } else {
                        com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceBoolean(this.val$context, 0, "phoneInfo", "productState1", Boolean.valueOf(0));
                        android.content.Context v8_7 = this.val$handler;
                        if (v8_7 == null) {
                            return;
                        } else {
                            v8_7.sendEmptyMessage(856);
                            return;
                        }
                    }
                }
            } else {
                com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceBoolean(this.val$context, 0, "phoneInfo", "productState1", Boolean.valueOf(1));
                return;
            }
        } else {
            return;
        }
    }
}
