package com.yunke.versioncontrol.activity;
 class WeworkManagerActivity$5 extends H1.e {
    final synthetic com.yunke.versioncontrol.activity.WeworkManagerActivity this$0;
    final synthetic String val$CHECKFILES_URL;
    final synthetic String val$CHECKFILES_URL_private;

    public WeworkManagerActivity$5(com.yunke.versioncontrol.activity.WeworkManagerActivity p1, String p2, String p3)
    {
        this.this$0 = p1;
        this.val$CHECKFILES_URL_private = p2;
        this.val$CHECKFILES_URL = p3;
        return;
    }

    public void onError(okhttp3.Call p1, Exception p2, int p3)
    {
        return;
    }

    public bridge synthetic void onResponse(Object p1, int p2)
    {
        this.onResponse(((String) p1), p2);
        return;
    }

    public void onResponse(String p4, int p5)
    {
        try {
            com.yunke.versioncontrol.activity.WeworkManagerActivity$5$1 v0_1 = new org.json.JSONObject(p4);
            String v4_11 = v0_1.optString("code");
        } catch (Exception) {
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1700(), "3没有绑定设备");
            return;
        }
        if (!v4_11.equals("10000")) {
            int v1_0 = com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1700();
            StringBuilder v2_1 = new StringBuilder(" 服务器问题，错误码：");
            v2_1.append(v4_11);
            v2_1.append(" 错误消息:");
            v2_1.append(v0_1.opt("message"));
            com.elvishew.xlog.XLog$Log.d(v1_0, v2_1.toString());
            return;
        } else {
            String v4_6 = v0_1.optString("data");
            if (!android.text.TextUtils.isEmpty(v4_6)) {
                String v5_3 = new org.json.JSONObject(v4_6);
                String v4_9 = v5_3.optString("domain");
                String v5_4 = v5_3.optInt("isPrivate", 0);
                if (!android.text.TextUtils.isEmpty(v4_9)) {
                    String v4_13;
                    if (v5_4 != 1) {
                        String v5_6 = new StringBuilder();
                        v5_6.append(com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1800(v4_9));
                        v5_6.append(this.val$CHECKFILES_URL);
                        v4_13 = v5_6.toString();
                    } else {
                        String v5_8 = new StringBuilder();
                        v5_8.append(com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1800(v4_9));
                        v5_8.append(this.val$CHECKFILES_URL_private);
                        v4_13 = v5_8.toString();
                    }
                    if (android.text.TextUtils.isEmpty(v4_13)) {
                        return;
                    } else {
                        com.yunke.versioncontrol.net.OkHttpHelper.getDataPostByOkhttpUtils(v4_13, "[]", 101010, new com.yunke.versioncontrol.activity.WeworkManagerActivity$5$1(this));
                        return;
                    }
                } else {
                    com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1700(), "2没有绑定设备");
                    return;
                }
            } else {
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1700(), "1没有绑定设备");
                return;
            }
        }
    }
}
