package com.yunke.versioncontrol.utils;
 class Constants$1 extends H1.e {
    final synthetic com.yunke.versioncontrol.net.protocol.BaseProtocol val$baseProtocol;
    final synthetic H1.e val$stringCallback;

    public Constants$1(H1.e p1, com.yunke.versioncontrol.net.protocol.BaseProtocol p2)
    {
        this.val$stringCallback = p1;
        this.val$baseProtocol = p2;
        return;
    }

    public void onError(okhttp3.Call p2, Exception p3, int p4)
    {
        p2 = com.yunke.versioncontrol.utils.Constants.access$000();
        StringBuilder v4_1 = new StringBuilder("DOMAIN_REQUEST_URL_YUNKE onError: ");
        v4_1.append(p3.getMessage());
        com.elvishew.xlog.XLog$Log.e(p2, v4_1.toString());
        return;
    }

    public bridge synthetic void onResponse(Object p1, int p2)
    {
        this.onResponse(((String) p1), p2);
        return;
    }

    public void onResponse(String p4, int p5)
    {
        int v0_2 = new org.json.JSONObject(p4);
        H1.e v4_11 = v0_2.optString("code");
        int v1_3 = v0_2.opt("message");
        if (!v4_11.equals("10000")) {
            int v0_1 = com.yunke.versioncontrol.utils.Constants.access$000();
            StringBuilder v2_2 = new StringBuilder(" 服务器问题，错误码：");
            v2_2.append(v4_11);
            v2_2.append(" 错误消息:");
            v2_2.append(v1_3);
            com.elvishew.xlog.XLog$Log.d(v0_1, v2_2.toString());
            return;
        } else {
            H1.e v4_4 = v0_2.optString("data");
            if (!android.text.TextUtils.isEmpty(v4_4)) {
                H1.e v4_7 = new org.json.JSONObject(v4_4).optString("domain");
                com.yunke.versioncontrol.utils.Constants.BINGDING_DOMAIN_URL = v4_7;
                if (!android.text.TextUtils.isEmpty(v4_7)) {
                    H1.e v4_9 = this.val$stringCallback;
                    if (v4_9 == null) {
                        return;
                    } else {
                        this.val$baseProtocol.getData(0, v4_9, 0);
                        return;
                    }
                } else {
                    com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.Constants.access$000(), "2没有绑定设备");
                    return;
                }
            } else {
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.Constants.access$000(), "1没有绑定设备");
                return;
            }
        }
    }
}
