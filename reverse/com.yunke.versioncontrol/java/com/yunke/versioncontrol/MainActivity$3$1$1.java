package com.yunke.versioncontrol;
 class MainActivity$3$1$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.MainActivity$3$1 this$2;
    final synthetic String val$response;

    public MainActivity$3$1$1(com.yunke.versioncontrol.MainActivity$3$1 p1, String p2)
    {
        this.this$2 = p1;
        this.val$response = p2;
        return;
    }

    public void run()
    {
        StringBuilder v3_2 = 0;
        try {
            H1.e v4_5 = new org.json.JSONObject(this.val$response);
            int v5_4 = v4_5.optString("code");
            Object v6_1 = v4_5.opt("message");
        } catch (com.yunke.versioncontrol.net.protocol.BaseProtocol v1_1) {
            H1.e v4_7 = new StringBuilder("3没有绑定设备:");
            v4_7.append(v1_1);
            com.elvishew.xlog.XLog$Log.d("MainActivity_VER", v4_7.toString());
            com.yunke.versioncontrol.MainActivity.access$1302(this.this$2.this$1.this$0, 5);
            if (v3_2 == null) {
                return;
            } else {
                com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.MainActivity$3$1$1$4(this, v3_2));
                return;
            }
        }
        if (!v5_4.equals("10000")) {
            StringBuilder v3_1 = new StringBuilder(" 服务器问题，错误码：");
            v3_1.append(v5_4);
            v3_1.append(" 错误消息:");
            v3_1.append(v6_1);
            com.elvishew.xlog.XLog$Log.d("MainActivity_VER", v3_1.toString());
            com.yunke.versioncontrol.MainActivity.access$1302(this.this$2.this$1.this$0, 5);
            if (v6_1 == null) {
                return;
            } else {
                com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.MainActivity$3$1$1$3(this, v6_1));
                return;
            }
        } else {
            com.yunke.versioncontrol.net.protocol.BaseProtocol v1_10 = v4_5.optString("data");
            if (!android.text.TextUtils.isEmpty(v1_10)) {
                com.yunke.versioncontrol.net.protocol.BaseProtocol v1_12 = new org.json.JSONObject(v1_10).optString("domain");
                com.yunke.versioncontrol.utils.Constants.BINGDING_DOMAIN_URL = v1_12;
                if (!android.text.TextUtils.isEmpty(v1_12)) {
                    com.yunke.versioncontrol.net.protocol.BaseProtocol v1_15 = this.this$2.this$1;
                    H1.e v4_4 = v1_15.val$stringCallback;
                    if (v4_4 == null) {
                        return;
                    } else {
                        v1_15.val$baseProtocol.getData(0, v4_4, 0);
                        return;
                    }
                } else {
                    com.elvishew.xlog.XLog$Log.d("MainActivity_VER", "2没有绑定设备");
                    com.yunke.versioncontrol.MainActivity.access$1302(this.this$2.this$1.this$0, 5);
                    if (v6_1 == null) {
                        return;
                    } else {
                        com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.MainActivity$3$1$1$2(this, v6_1));
                        return;
                    }
                }
            } else {
                com.elvishew.xlog.XLog$Log.d("MainActivity_VER", "1没有绑定设备");
                com.yunke.versioncontrol.MainActivity.access$1302(this.this$2.this$1.this$0, 5);
                if (v6_1 == null) {
                    return;
                } else {
                    com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.MainActivity$3$1$1$1(this, v6_1));
                    return;
                }
            }
        }
    }
}
