package com.yunke.versioncontrol.activity;
 class WeworkManagerActivity$2 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.activity.WeworkManagerActivity this$0;

    public WeworkManagerActivity$2(com.yunke.versioncontrol.activity.WeworkManagerActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        try {
            String v0_0 = this.this$0;
            com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1600(v0_0, v0_0.getApplicationContext());
            return;
        } catch (String v0_2) {
            String v1_1 = com.yunke.versioncontrol.activity.WeworkManagerActivity.access$1700();
            StringBuilder v2_0 = new StringBuilder("check_env_btn:");
            v2_0.append(v0_2);
            com.elvishew.xlog.XLog$Log.d(v1_1, v2_0.toString());
            return;
        }
    }
}
