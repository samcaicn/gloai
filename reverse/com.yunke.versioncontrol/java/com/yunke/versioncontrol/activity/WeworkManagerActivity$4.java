package com.yunke.versioncontrol.activity;
 class WeworkManagerActivity$4 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.activity.WeworkManagerActivity this$0;

    public WeworkManagerActivity$4(com.yunke.versioncontrol.activity.WeworkManagerActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        try {
            String v0_7 = this.this$0.getContentResolver().call(android.net.Uri.parse("content://com.android.wework.database.global.GlobalContentProvider/"), "queryUploadStatus", 0, 0);
            String v1_0 = android.os.Message.obtain();
            v1_0.setData(v0_7);
            v1_0.what = 1;
            com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1300(this.this$0).sendMessage(v1_0);
            return;
        } catch (String v0_5) {
            String v1_1 = com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1700();
            StringBuilder v2_1 = new StringBuilder("queryUploadStatus:");
            v2_1.append(v0_5);
            com.elvishew.xlog.XLog$Log.d(v1_1, v2_1.toString());
            return;
        }
    }
}
