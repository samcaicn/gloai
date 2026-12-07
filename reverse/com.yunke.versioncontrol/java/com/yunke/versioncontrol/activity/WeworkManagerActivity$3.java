package com.yunke.versioncontrol.activity;
 class WeworkManagerActivity$3 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.activity.WeworkManagerActivity this$0;
    final synthetic android.os.Bundle val$queryBundle;
    final synthetic android.net.Uri val$uri;

    public WeworkManagerActivity$3(com.yunke.versioncontrol.activity.WeworkManagerActivity p1, android.net.Uri p2, android.os.Bundle p3)
    {
        this.this$0 = p1;
        this.val$uri = p2;
        this.val$queryBundle = p3;
        return;
    }

    public void run()
    {
        try {
            android.os.Handler v0_7 = this.this$0.getContentResolver().call(this.val$uri, "queryHisUploadStatus", 0, this.val$queryBundle);
        } catch (android.os.Handler v0_5) {
            android.os.Message v1_1 = com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1700();
            StringBuilder v2_1 = new StringBuilder("query_his_status_btn_1:");
            v2_1.append(v0_5);
            com.elvishew.xlog.XLog$Log.d(v1_1, v2_1.toString());
            return;
        }
        if (v0_7 != null) {
            android.os.Message v1_0 = android.os.Message.obtain();
            v1_0.setData(v0_7);
            v1_0.what = 11;
            com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1300(this.this$0).sendMessage(v1_0);
            return;
        } else {
            return;
        }
    }
}
