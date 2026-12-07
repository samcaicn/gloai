package com.yunke.versioncontrol.activity;
 class WeworkManagerActivity$5$1 extends H1.e {
    final synthetic com.yunke.versioncontrol.activity.WeworkManagerActivity$5 this$1;

    public WeworkManagerActivity$5$1(com.yunke.versioncontrol.activity.WeworkManagerActivity$5 p1)
    {
        this.this$1 = p1;
        return;
    }

    public declared_synchronized void onError(okhttp3.Call p1, Exception p2, int p3)
    {
        return;
    }

    public bridge synthetic void onResponse(Object p1, int p2)
    {
        this.onResponse(((String) p1), p2);
        return;
    }

    public declared_synchronized void onResponse(String p5, int p6)
    {
        int v2_1 = com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1700();
        StringBuilder v3_1 = new StringBuilder("checkFile response : ");
        v3_1.append(p5);
        v3_1.append(" id:");
        v3_1.append(p6);
        com.elvishew.xlog.XLog$Log.d(v2_1, v3_1.toString());
        com.yunke.versioncontrol.activity.WeworkManagerActivity v5_2 = new org.json.JSONObject(p5).optString("code");
        String v6_5 = new android.os.Bundle();
        if (!v5_2.equals("10000")) {
            v6_5.putString("api", this.this$1.this$0.getString(2131755054));
        } else {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1700(), " 文件校验接口异常 本次备份忽略 onResponse ");
            v6_5.putString("api", this.this$1.this$0.getString(2131755327));
        }
        com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1900(this.this$1.this$0, 7, 6000, v6_5);
        return;
    }
}
